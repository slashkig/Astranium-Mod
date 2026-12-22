package astramod.ai.types;

import arc.math.*;
import mindustry.ai.types.*;
import mindustry.gen.*;
import astramod.entities.UnitUtil;

public class CommandInterceptorAI extends CommandAI {
	@Override public Teamc target(float x, float y, float range, boolean air, boolean ground) {
		return UnitUtil.bestInterceptorTarget(unit, x, y, range, air, ground);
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

	@Override public void commandTarget(Teamc moveTo, boolean stopAtTarget) {
		if (moveTo instanceof Unit) {
			super.commandTarget(moveTo, stopAtTarget);
		}
	}
}