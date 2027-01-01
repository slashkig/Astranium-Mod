package astramod.graphics;

import arc.graphics.Color;
import arc.util.Log;
import mindustry.game.Team;

public class AstraPal {
	public static Color
		waterBubble = Color.valueOf("7693e3"),
		ironSmoke = Color.valueOf("ffc099"),
		siliconSmoke = Color.valueOf("ffef99"),
		glassSmoke = Color.valueOf("efc9b9"),
		plasmaGlowBlue = Color.valueOf("9292ff"),
		plasmaGlowPurple = Color.valueOf("c080ff"),
		crystalRed = Color.valueOf("ff0044"),
		crystalGlow = Color.valueOf("f0c2ce"),
		powerGlow = Color.valueOf("ffe08f"),
		mend = Color.valueOf("84f491"),

		hemaFront = Color.valueOf("d89a7d"),
		hemaBack = Color.valueOf("bf7656"),
		leadFront = Color.valueOf("c0b9cd"),
		leadBack = Color.valueOf("a096b5"),
		ironFront = Color.valueOf("fffea7"),
		ironBack = Color.valueOf("ff6c52"),
		graphiteFront = Color.valueOf("c3cce3"),
		graphiteBack = Color.valueOf("a6b2ca"),
		titaniumFront = Color.valueOf("99c9ff"),
		titaniumBack = Color.valueOf("7baadf"),
		lithiumFront = Color.valueOf("ff5555"),
		lithiumBack = Color.valueOf("d80000"),
		crystalBright = Color.valueOf("ffabc1"),
		crystalFront = Color.valueOf("fb8aa8"),
		crystalBack = Color.valueOf("ef3a6a"),
		crystalDark = Color.valueOf("b90031"),
		magnetFront = Color.white,
		magnetBack = Color.valueOf("ffadad"),
		steelFront = Color.white,
		steelBack = Color.valueOf("ffe4b0"),
		neoFront = Color.valueOf("fff3a3"),
		neoBack = Color.valueOf("ffc400"),
		astraFront = Color.valueOf("a052ff"),
		astraBack = Color.valueOf("6100ff"),
		freezeFront = Color.valueOf("4df0ff"),
		freezeBack = Color.valueOf("00a7ff"),
		freezeMist = Color.valueOf("b0f8ff"),

		sapBulletDarker = Color.valueOf("4237bff"),

		darkerOutline = Color.valueOf("181818"),
		siegeMachineOutline = Color.valueOf("1c032e"),

		fireBulletFront = Color.valueOf("ffbf75"),
		fireBulletBack = Color.valueOf("d17104"),

		lightChemFire = Color.valueOf("ff8b8b"),
		darkChemFire = Color.valueOf("ff0000"),
		darkerChemFire = Color.valueOf("820000"),

		missileOrange = Color.valueOf("ff997d"),
		missileOrangeBack = Color.valueOf("ff3700"),

		sonicShotFront = Color.valueOf("a8e9ff"),
		sonicShotBack = Color.valueOf("a8e9ff"),

		heat = Color.valueOf("f9350f"),
		sonicHeat = Color.valueOf("92f0fc"),
		smokeScreen = Color.valueOf("b8b8b8"),

		waterWaveLightest = Color.valueOf("8ea1ff"),
		waterWaveLight = Color.valueOf("627cff"),
		waterWave = Color.valueOf("4c60b8"),

		aaFront = Color.valueOf("c2fdff"),
		aaBack = Color.valueOf("00f3fb"),
		aaDark = Color.valueOf("00bcfa"),

		testPink = Color.valueOf("ff22ff"),
		testPinkDark = Color.valueOf("ee00ee");


	public static Color[] teamFaded;

	public static void load() {
		Log.info("Loading palette");

		teamFaded = new Color[Team.all.length];
		for (Team team : Team.all) {
			teamFaded[team.id] = team.color.cpy().a(0.5f);
		}
	}
}