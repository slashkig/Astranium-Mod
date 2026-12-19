package astramod.type.unit;

import astramod.graphics.AstraPal;
import mindustry.gen.Sounds;
import mindustry.type.unit.*;

public class BombUnitType extends MissileUnitType {
	public BombUnitType(String name) {
		super(name);

		targetAir = false;
		homingDelay = 10000f;
		maxRange = 6f;
		hittable = targetable = false;

		drawCell = true;
		outlineColor = AstraPal.darkerOutline;

		lowAltitude = true;
		engineSize = -1f;
		trailLength = -1;

		deathSound = Sounds.explosionArtillery;
	}
}