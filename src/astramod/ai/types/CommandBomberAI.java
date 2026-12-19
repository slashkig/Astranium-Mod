package astramod.ai.types;

import arc.math.Angles;
import mindustry.ai.types.*;

public class CommandBomberAI extends CommandAI {
	public float turnRadius;

	public CommandBomberAI(float turnRadius) {
		this.turnRadius = turnRadius;
	}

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