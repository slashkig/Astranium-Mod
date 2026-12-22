package astramod.entities.comp;

import ent.anno.Annotations.*;
import mindustry.ai.types.*;
import mindustry.entities.units.*;
import mindustry.gen.*;
import mindustry.type.*;

@EntityComponent abstract class CustomCommandComp implements Unitc {
	@Import UnitController controller;
	@Import UnitType type;

	@MethodPriority(-1) public void afterRead() {
		setNewController();
	}

	@MethodPriority(-1) public void afterSync() {
		setNewController();
	}

	public void setNewController() {
		// Don't set a new controller if it's not a CommandAI or if it's already a custom subclass
		if (!(controller instanceof CommandAI current) || controller.getClass() != CommandAI.class) return;

		CommandAI created = type.createController(self()) instanceof CommandAI ai ? ai : null;
		if (created == null) return;

		created.targetPos = current.targetPos;
		created.setupLastPos();
		created.readAttackTarget = current.readAttackTarget;
		created.attackTarget = current.attackTarget;
		created.command = current.command;
		created.commandQueue = current.commandQueue;

		controller = created;
	}
}