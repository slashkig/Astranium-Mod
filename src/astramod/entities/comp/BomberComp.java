package astramod.entities.comp;

import ent.anno.Annotations.*;
import mindustry.ai.types.*;
import mindustry.entities.units.*;
import mindustry.gen.*;
import mindustry.type.*;
import astramod.ai.types.*;

@EntityComponent abstract class BomberComp implements Unitc {
	@Import UnitController controller;
	@Import UnitType type;

	@MethodPriority(-1) public void afterRead() {
		if (controller instanceof CommandAI && !(controller instanceof CommandBomberAI)) {
			controller = newController();
		}
	}

	@MethodPriority(-1) public void afterSync() {
		if (controller instanceof CommandAI && !(controller instanceof CommandBomberAI)) {
			controller = newController();
		}
	}

	public CommandAI newController() {
		CommandAI current = controller instanceof CommandAI ai ? ai : null;
		CommandAI created = type.createController(self()) instanceof CommandAI ai ? ai : null;
		if (current == null) return created;
		if (created == null) return current;

		created.targetPos = current.targetPos;
		created.setupLastPos();
		created.readAttackTarget = current.readAttackTarget;
		created.attackTarget = current.attackTarget;
		created.command = current.command;
		created.commandQueue = current.commandQueue;

		return created;
	}
}