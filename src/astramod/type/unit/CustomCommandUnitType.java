package astramod.type.unit;

import arc.func.Prov;
import mindustry.ai.types.*;

public class CustomCommandUnitType extends AstraUnitType {
	public Prov<CommandAI> commandController = CommandAI::new;

	public CustomCommandUnitType(String name) {
		super(name);
		controller = u -> !playerControllable || (u.team.isAI() && !u.team.rules().rtsAi) ? aiController.get() : commandController.get();
	}
}