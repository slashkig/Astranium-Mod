package astramod.ai.types;

import arc.math.*;
import arc.util.*;
import mindustry.ai.types.*;
import mindustry.entities.*;
import mindustry.entities.units.*;
import mindustry.gen.*;
import astramod.AstraVars;
import astramod.entities.UnitUtil;

public class InterceptorAI extends FlyingAI implements FormationAI {
	public static final int maxEscortChain = 8;

	@Nullable protected Unit escortTarget;
	protected int escortSide;
	protected int escortLevel;
	@Nullable private Unit left, right;

	@Override @Nullable public Unit getLeft() { return left; }
	@Override @Nullable public Unit getRight() { return right; }

	@Override public void setLeft(@Nullable Unit unit) { left = unit; }
	@Override public void setRight(@Nullable Unit unit) { right = unit; }

	@Override public int getSide(Hitboxc escort) {
		if (escortSide == -1 && hasLeft() && getLeft() != escort) {
			return 1;
		} else if (escortSide == 1 && hasRight() && getRight() != escort) {
			return -1;
		} else return escortSide;
	}

	public boolean validEscort() {
		return escortTarget != null && escortTarget.isValid();
	}

	@Override public boolean isEscortable(Unit unit) {
		if (validEscort() && FormationAI.super.isEscortable(unit)) {
			InterceptorAI current = this;
			int chain = 1;
			while (current.escortTarget != null) {
				if (chain++ > maxEscortChain || current.escortTarget == unit || current.escortTarget == this.unit) {
					return false;
				} else if (current.escortTarget.controller() instanceof InterceptorAI next) {
					current = next;
				} else return true;
			}
			return true;
		}
		return false;
	}

	@Override public void updateMovement() {
		super.updateMovement();

		if (target == null) {
			if (validEscort() && escortTarget.controller() instanceof FormationAI ai && ai.isEscortable(unit)) {
				moveTo(ai.escortPos(unit, escortSide), 10f, 0f, false, null);
			} else if (unit.team.isAI()) {
				moveTo(unit.closestEnemyCore(), unit.range());
			}

			if (timer.get(timerTarget2, !validEscort() ? 40f : 90f)) {
				Unit newEscort = Units.closest(unit.team, unit.x, unit.y, AstraVars.aiFormationSpacing + unit.range() * 2f,
					u -> u != unit && u.controller() instanceof FormationAI ai && ai.isEscortable(unit)
				);

				if (newEscort != escortTarget && validEscort() && escortTarget.controller() instanceof FormationAI ai) {
					if (escortSide == -1) ai.setLeft(null);
					else if (escortSide == 1) ai.setRight(null);
				}

				escortTarget = newEscort;
				if (escortTarget != null) {
					FormationAI ai = (FormationAI)escortTarget.controller();

					escortSide = ai.getSide(unit);
					if (escortSide == -1) ai.setLeft(unit);
					else if (escortSide == 1) ai.setRight(unit);
				}
			}
		}
	}

	@Override public void circleAttack(float circleLength) {
		if (target == null) return;

		vec.set(target).sub(unit);
		float diff = Angles.angleDist(unit.angleTo(target), unit.rotation());
		float speed = prefSpeed();

		if (target instanceof Unit u && u.collisionLayer() == unit.collisionLayer()) {
			float avoidDist = u.physicSize() * 2f + 30f;
			if (turningAway) {
				vec.setLength(prefSpeed()).scl(-1f);
				unit.movePref(vec);

				if (!unit.within(u, unit.type.circleTargetRadius * 0.5f + u.physicSize())) {
					turningAway = false;
				}
				return;
			} else if (unit.within(u, avoidDist)) {
				turningAway = true;
			}
		}

		if (diff > 70f && vec.len() < circleLength) {
			if (!unit.type.omniMovement && target instanceof Unit u && UnitUtil.isTargeting(u, unit)
			&& diff > 180f - 45f * UnitUtil.interceptorAngularWeight / (UnitUtil.interceptorAngularWeight + unit.type.rotateSpeed)) {
				speed *= 0.5f;
			} else {
				vec.setAngle(unit.vel().angle());
			}
		} else if (unit.type.omniMovement) {
			vec.setAngle(Angles.moveToward(unit.vel().angle(), vec.angle(), 6f));
		}

		vec.setLength(speed);
		unit.movePref(vec);
	}

	@Override public Teamc findMainTarget(float x, float y, float range, boolean air, boolean ground) {
		return UnitUtil.bestInterceptorTarget(unit, x, y, range, air, ground);
	}

	@Override public Teamc findTarget(float x, float y, float range, boolean air, boolean ground) {
		return checkTarget(target, x, y, range) ? target
			: unit.mounts[0].weapon.bullet.collidesTiles ? target(x, y, range, air, ground)
			: findMainTarget(x, y, range, air, ground);
	}

	@Override public float prefSpeed() {
		return validEscort() && unit.dst(escortTarget) < AstraVars.aiFormationSpacing + unit.hitSize + escortTarget.hitSize
			? Math.min(escortTarget.controller() instanceof AIController ai ? ai.prefSpeed() : escortTarget.speed(), unit.speed())
			: super.prefSpeed();
	}
}