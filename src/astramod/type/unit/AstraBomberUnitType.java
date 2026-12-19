package astramod.type.unit;

import astramod.ai.types.*;

public class AstraBomberUnitType extends AstraUnitType {
	public AstraBomberUnitType(String name, float turnRadius) {
		super(name);

		aiController = () -> new BomberAI(turnRadius);
		controller = u -> !playerControllable || (u.team.isAI() && !u.team.rules().rtsAi) ? aiController.get() : new CommandBomberAI(turnRadius);
		flying = true;
		targetAir = false;
		circleTarget = true;
		omniMovement = false;
	}
}