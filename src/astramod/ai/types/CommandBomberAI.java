package astramod.ai.types;

import arc.math.*;
import arc.util.*;
import mindustry.ai.types.*;
import mindustry.gen.*;

public class CommandBomberAI extends CommandAI implements FormationAI {
	public float turnRadius;
	@Nullable private Unit left, right;

	public CommandBomberAI(float turnRadius) {
		this.turnRadius = turnRadius;
	}

	@Override @Nullable public Unit getLeft() { return left; }
	@Override @Nullable public Unit getRight() { return right; }

	@Override public void setLeft(@Nullable Unit unit) { left = unit; }
	@Override public void setRight(@Nullable Unit unit) { right = unit; }

	@Override public void circleAttack(float circleLength) {
		if (target == null) return;

		vec.set(target).sub(unit);

		if (turningAway) {
			vec.setLength(prefSpeed()).scl(-1f);
			unit.movePref(vec);

			if (!unit.within(target, unit.type.circleTargetRadius)) {
				turningAway = false;
			}
			return;
		} else if (unit.mounts[0].reload > 0f && unit.within(target, turnRadius)) {
			turningAway = true;
		}

		if (Angles.angleDist(unit.angleTo(target), unit.rotation()) > 70f && vec.len() < circleLength) {
			vec.setAngle(unit.vel().angle());
		} else if (unit.type.omniMovement) {
			vec.setAngle(Angles.moveToward(unit.vel().angle(), vec.angle(), 6f));
		}

		vec.setLength(prefSpeed());
		unit.movePref(vec);
	}
}