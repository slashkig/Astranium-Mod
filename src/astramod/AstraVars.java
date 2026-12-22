package astramod;

import astramod.game.*;

public class AstraVars {
	public static final float aiFormationSpacing = 40f;

	public static WindLogic windManager;

	public static void init() {
		windManager = new WindLogic();
	}
}