package astramod.type.unit;

import astramod.ai.types.*;

public class AstraBomberUnitType extends CustomCommandUnitType {
	public AstraBomberUnitType(String name, float turnRadius) {
		super(name);

		aiController = () -> new BomberAI(turnRadius);
		commandController = () -> new CommandBomberAI(turnRadius);
		flying = true;
		targetAir = false;
		circleTarget = true;
		omniMovement = false;
	}
}