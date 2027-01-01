package astramod.content;

import arc.math.*;
import arc.math.geom.*;
import arc.graphics.*;
import arc.graphics.g2d.*;
import arc.struct.*;
import arc.util.Tmp;
import mindustry.entities.effect.*;
import mindustry.graphics.*;
import mindustry.content.*;
import mindustry.entities.*;
import mindustry.entities.bullet.*;
import mindustry.gen.*;
import astramod.graphics.*;

public class AstraFx {
	public static final Rand rand = new Rand();
	public static final Vec2 vec = new Vec2();
	public static final float DEFAULT_LIFETIME = 12f;

	// Default values for dynamicExplosion()
	public static final int BIT_DENSITY = 10;
	public static final float EXPLOSION_LIFETIME = 40f;

	// Default values for snowflake()
	public static final float SNOWFLAKE_LIFETIME = 100f;

	// Default values for waves
	public static final float WAVE_LIFE = 7f;
	public static final float WAVE_STROKE = 0.5f;

	public static final Effect

	pulverizePurple = new Effect(40f, e -> {
		Angles.randLenVectors(e.id, 5, 3f + 8f * e.fin(), (x, y) -> {
			Draw.color(AstraPal.plasmaGlowPurple, Pal.stoneGray, e.fin());
			Fill.square(e.x + x, e.y + y, 0.5f + 2f * e.fout(), 45f);
		});
	}),

	steamGenerate = new Effect(100f, e -> {
		Draw.color(AstraFluids.steam.color);
		Draw.alpha(0.8f * e.fslope());

		rand.setSeed(e.id);
		for (int i = 0; i < 6; i++) {
			Fx.v.trns(Fx.rand.random(360f), Fx.rand.random(e.finpow() * 14f)).add(e.x, e.y);
			Fill.circle(Fx.v.x, Fx.v.y, Fx.rand.random(1.4f, 3.4f));
		}
	}).layer(Layer.bullet - 1f),

	oilSmoke = new Effect(180f, e -> {
		float length = 3f + e.finpow() * 20f;
		Fx.rand.setSeed(e.id);
		for (int i = 0; i < 13; i++) {
			Fx.v.trns(Fx.rand.random(360f), Fx.rand.random(length));
			float sizer = Fx.rand.random(1.3f, 3.7f);

			e.scaled(e.lifetime * Fx.rand.random(0.5f, 1f), b -> {
				Draw.color(Color.grays(0.3f), b.fslope());

				Fill.circle(e.x + Fx.v.x, e.y + Fx.v.y, sizer + b.fslope() * 1.2f);
			});
		}
	}).startDelay(30f),

	wallShieldBreak = new Effect(40f, e -> {
		Draw.color(e.color);
		Lines.stroke(3f * e.fout());
		Lines.poly(e.x, e.y, 8, e.rotation + e.fin(), 22.5f);
	}),

	colorLaser = new Effect(8f, e -> {
		Color color = e.data instanceof Teamc t ? t.team().color : e.color;
		Draw.color(Color.white, color, e.fin());
		Lines.stroke(0.5f + e.fout());
		Lines.circle(e.x, e.y, 5f * e.fin());

		Drawf.light(e.x, e.y, 23f, color, 0.7f * e.fout());
	}),

	sonicPulse = new Effect(DEFAULT_LIFETIME, e -> {
		Draw.color(Color.white, AstraPal.sonicShotBack, e.fin());
		Lines.stroke(0.5f + e.fout());
		Lines.circle(e.x, e.y, 3f * e.fin());

		Drawf.light(e.x, e.y, 23f, AstraPal.sonicShotBack, 0.7f * e.fout());
	}),

	sonicHit = new Effect(20f, e -> {
		Draw.color(Color.white, AstraPal.sonicShotBack, e.fin());
		Lines.stroke(0.1f + e.fout());
		Lines.circle(e.x, e.y, 8f * e.fin());
	}),

	emberCoalFlame = new MultiEffect(
		new Effect(40f, 80f, e -> {
			Draw.color(Pal.lightFlame, Pal.darkFlame, Pal.darkerGray, e.finpowdown());
			Draw.alpha(e.fout() * 2f);

			rand.setSeed(e.id);
			Angles.randLenVectors(e.id, 12, 4f + 75f * e.finpow(), e.rotation, 25f, (x, y) -> {
				Fill.circle(e.x + x, e.y + y, 1.2f + rand.random(1f, 5f) * e.fin());
				Drawf.light(e.x, e.y, e.finpow() * 3f, Pal.lightFlame, e.foutpow() + 0.4f);
			});
		}),
		FlareFx.energyFlare(Pal.lightFlame, Pal.darkFlame, Pal.darkFlame, 0.7f)
	),

	emberPyraFlame = new MultiEffect(
		new Effect(40f, 80f, e -> {
			Draw.color(Pal.lightPyraFlame, Pal.darkPyraFlame, Pal.darkFlame, e.finpowdown());
			Draw.alpha(e.fout() * 4f);

			rand.setSeed(e.id);
			Angles.randLenVectors(e.id, 12, 5f + 90f * e.finpow(), e.rotation, 20f, (x, y) -> {
				Fill.circle(e.x + x, e.y + y, 0.7f + e.fin() * rand.random(4f, 8f));
				Drawf.light(e.x, e.y, e.fin() * 6f, Pal.lightPyraFlame, e.fout() + 0.8f);
			});
		}),
		FlareFx.energyFlare(Pal.lightPyraFlame, Pal.darkPyraFlame, Pal.darkFlame, 1f)
	),

	// TODO: Give a Status Effect Fx a makeover.
	applyShield = new Effect(20f, e -> {
		Draw.color(e.color);
		Draw.alpha(e.fslope());
		Icon.defense.draw(e.x - 4f, e.y - 4f, 8f, 8f);
	}),

	magnetized = new Effect(60f, e -> {
		rand.setSeed(e.id);

		Draw.color(AstraPal.astraBack, AstraPal.astraFront, e.fslope());
		Draw.alpha(e.fout());
		Angles.randLenVectors(e.id, 1, 2f + e.fslope() * 20f, (x, y) -> {
			Fill.poly(e.x + x, e.y + y, 6, rand.random(1.5f, 3f));
		});
	}).layer(Layer.effect + 1f).followParent(true).rotWithParent(true),

	radiate = new Effect(30f, e -> {
		rand.setSeed(e.id);

		Draw.color(e.color, Color.white, e.fin());
		Lines.stroke(0.2f + 0.8f * e.fout());
		vec.trns(e.data instanceof Position pos ? pos.angleTo(e.x, e.y) : rand.random(360f),
			rand.random(2f + e.fin() * 16f));
		Lines.line(e.x + vec.x * 0.5f, e.y + vec.y * 0.5f, e.x + vec.x, e.y + vec.y);
	}),

	// TODO: Give a new makeover for next update. Including Overcharged effects.
	// Reminder: Use dynamicExplosion() for the explosion effect.
	charged1 = new Effect(40f, e -> {
		Draw.color(AstraPal.crystalBack);
		Angles.randLenVectors(e.id, 4, 1f + 8f * e.fin(), (x, y) -> {
			Fill.circle(e.x + x, e.y + y, 4f * e.fslope());
		});
	}),

	charged2 = new Effect(40f, e -> {
		Draw.color(AstraPal.crystalFront, AstraPal.crystalBack, e.fout());
		Angles.randLenVectors(e.id, 2, 1f + 8f * e.fin(), (x, y) -> {
			Fill.circle(e.x + x, e.y + y, 4f * e.fslope());
		});

		e.scaled(15f, c -> {
			rand.setSeed(e.id);
			Seq<Vec2> lines = new Seq<>();
			float sparkX = e.x, sparkY = e.y;
			for (int i = 0; i < 3; i++) {
				lines.add(new Vec2(sparkX + rand.range(4f), sparkY + rand.range(4f)));
			}

			Lines.stroke(3f * e.fout());
			Draw.color(AstraPal.crystalGlow, AstraPal.crystalFront, e.fin());
			for (int i = 0; i < lines.size - 1; i++) {
				Vec2 cur = lines.get(i);
				Vec2 next = lines.get(i + 1);

				Lines.line(cur.x, cur.y, next.x, next.y, false);
			}

			for (Vec2 p : lines) {
				Fill.circle(p.x, p.y, Lines.getStroke() / 2f);
			}
		});
	}),

	charged3 = new Effect(40f, e -> {
		Draw.color(AstraPal.crystalGlow, AstraPal.crystalFront, AstraPal.crystalBack, e.fout());
		Angles.randLenVectors(e.id, 4, 1f + 8f * e.fin(), (x, y) -> {
			Fill.circle(e.x + x, e.y + y, 4f * e.fslope());
		});

		e.scaled(25f, c -> {
			rand.setSeed(e.id);
			Seq<Vec2> lines = new Seq<>();
			float sparkX = e.x, sparkY = e.y;
			for (int i = 0; i < 5; i++) {
				lines.add(new Vec2(sparkX + rand.range(12f), sparkY + rand.range(12f)));
			}

			Lines.stroke(3f * e.fout());
			Draw.color(Color.white, AstraPal.crystalGlow, e.fin());
			for (int i = 0; i < lines.size - 1; i++) {
				Vec2 cur = lines.get(i);
				Vec2 next = lines.get(i + 1);

				Lines.line(cur.x, cur.y, next.x, next.y, false);
			}

			for (Vec2 p : lines) {
				Fill.circle(p.x, p.y, Lines.getStroke() / 2f);
			}
		});
	}),

	overcharged1 = new Effect(20f, e -> {
		if (!(e.data instanceof Unit unit)) return;

		float radius = unit.hitSize() * 1.3f;

		e.scaled(16f, c -> {
			float length = (radius / 2f + c.finpow() * radius * 1.25f) * c.fin();

			Lines.stroke(0.5f + 2f * c.fout());
			Draw.color(AstraPal.crystalFront);
			Angles.randLenVectors(e.id, (int)(radius * 1.2f) + 3, length, (x, y) -> {
				Lines.lineAngle(c.x + x, c.y + y, Mathf.angle(x, y), 0.5f + 10f * e.fin());

			});
		});

		Draw.color(AstraPal.crystalBack, e.fin());
		Lines.stroke(e.fout() + 6f);
		Lines.circle(e.x, e.y, radius * e.fin());
	}),

	overcharged2 = new Effect(20f, e -> {
		if (!(e.data instanceof Unit unit)) return;

		float rad = unit.hitSize() * 1.4f;

		e.scaled(16f, c -> {
			float length = (rad / 2f + c.finpow() * rad * 1.25f) * c.fin();

			Draw.color(AstraPal.crystalFront, AstraPal.crystalBack, c.fin());
			Lines.stroke(0.5f + 2f * c.fout());
			Angles.randLenVectors(e.id, (int)(rad * 1.2f), length, (x, y) -> {
				Lines.lineAngle(c.x + x, c.y + y, Mathf.angle(x, y), 0.5f + 15f * e.fin());
			});
		});

		Draw.color(AstraPal.crystalFront, AstraPal.crystalBack, e.fin());
		Lines.stroke(8f * e.fout());
		Lines.circle(e.x, e.y, rad * e.fin());
		Lines.stroke(6f * e.fout());
		Lines.circle(e.x, e.y, (rad * 0.75f) * e.fin());
	}),

	overcharged3 = new Effect(20f, e -> {
		if (!(e.data instanceof Unit unit)) return;

		float rad = unit.hitSize() * 1.6f;

		e.scaled(18f, c -> {
			float length = (rad / 2f + c.finpow() * rad * 1.25f) * c.fin();

			Draw.color(AstraPal.crystalGlow, AstraPal.crystalFront, AstraPal.crystalBack, c.fin());
			Lines.stroke(0.5f + 2f * c.fout());
			Angles.randLenVectors(e.id, (int)(rad * 1.2f), length, (x, y) -> {
				Lines.lineAngle(c.x + x, c.y + y, Mathf.angle(x, y), 0.5f + 20f * e.fin());
			});
		});

		Draw.color(AstraPal.crystalGlow, AstraPal.crystalFront, AstraPal.crystalBack, e.fin());
		Lines.stroke(12f * e.fout());
		Lines.circle(e.x, e.y, rad * e.fin());
		Lines.stroke(8f * e.fout());
		Lines.circle(e.x, e.y, (rad * 0.75f) * e.fin());
		Lines.stroke(6f * e.fout());
		Lines.circle(e.x, e.y, (rad * 0.5f) * e.fin());
	}),

	hitSniper = new Effect(18f, e -> {
		Draw.color(Color.white, Pal.lightOrange, e.fin());
		Lines.stroke(0.5f + e.fout());
		Angles.randLenVectors(e.id, 5, 15f * e.fin(), (x, y) -> {
			float ang = Mathf.angle(x, y);
			Lines.lineAngle(e.x + x, e.y + y, ang, 1f + 5f * e.fout());
		});

		float w = 4f * e.fout();
		float l = 20f;
		Draw.color(Color.white, Pal.lightOrange, e.fin());
		Drawf.tri(e.x, e.y, w, l, e.rotation);
		Drawf.tri(e.x, e.y, w, l, e.rotation + 180f);
		Drawf.light(e.x, e.y, 20f, Pal.lightOrange, e.foutpowdown() * 0.7f);
	}),

	shootMeissa = new MultiEffect(
		new Effect(DEFAULT_LIFETIME, e -> {
			Draw.color(AstraPal.crystalFront, AstraPal.crystalBack, e.fin());
			Lines.stroke(0.5f + e.fout());
			Lines.circle(e.x, e.y, e.fin() * 5f);
		}),
		FlareFx.energyFlare(AstraPal.crystalFront, AstraPal.crystalBack, AstraPal.crystalDark)
	),

	saiphCharge = new Effect(30f, e -> {
		Draw.color(AstraPal.crystalFront, AstraPal.crystalBright, e.fout());

		Lines.stroke(0.2f + 2f * e.fout());
		Angles.randLenVectors(e.id, 14, 1f + 20f * e.fout(), e.rotation, 120f, (x, y) -> {
			Lines.lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), 1f + 3f * e.fslope());
			Drawf.light(e.x, e.y, 12f, AstraPal.astraFront, 0.6f * e.fout());
		});

		float fade = e.fin();
		Draw.color(AstraPal.crystalRed, AstraPal.crystalBack, fade);
		Fill.circle(e.x, e.y, 3f * fade);

		Draw.color(AstraPal.crystalBack, AstraPal.crystalFront, fade);
		Fill.circle(e.x, e.y, 2f * fade);
		Drawf.light(e.x, e.y, 16f, AstraPal.crystalBack, 0.8f * fade);
	}),

	saiphShoot = new MultiEffect(
		new Effect(9f, 80f, e -> {
			Draw.color(AstraPal.crystalFront, AstraPal.crystalBack, e.finpow());
			Lines.stroke(0.2f + 2f * e.fout());
			Lines.circle(e.x, e.y, 22f * e.fin());
		}),
		FlareFx.tFlare(AstraPal.crystalBright, AstraPal.crystalFront, AstraPal.crystalDark, 2f)
	),

	hitLiquid = new Effect(16, e -> {
		Draw.color(e.color, 1f);

		Angles.randLenVectors(e.id, 5, 1f + 15f * e.fin(), e.rotation, 60f, (x, y) -> {
			Fill.circle(e.x + x, e.y + y, 2f * e.fout());
		});
	}).layer(Layer.effect + 1f),

	shootLiquid = new Effect(15f, 80f, e -> {
		Draw.color(e.color, 1f);

		Angles.randLenVectors(e.id, 2, 15f * e.finpow(), e.rotation, 11f, (x, y) -> {
			Fill.circle(e.x + x, e.y + y, 0.5f + 2.5f * e.fout());
		});
	}).layer(Layer.effect + 1f),

	shootGas = new Effect(15f, 80f, e -> {
		Draw.color(e.color);
		Draw.alpha(e.fout() * 2f);

		Angles.randLenVectors(e.id, 1, 15f * e.finpow(), e.rotation, 11f, (x, y) -> {
			Fill.circle(e.x + x, e.y + y, 0.5f + 2.5f * e.fin());
		});
	}),

	magneticMine = new Effect(40f, e -> {
		float rad = AstraBlocks.magneticMine.destroyBullet.splashDamageRadius;

		rand.setSeed(e.id);

		Draw.color(AstraPal.astraFront);
		Angles.randLenVectors(e.id, 20, rad * e.fout(), (x, y) -> {
			Fill.poly(e.x + x, e.y + y, 6, (3f + rand.random(0f, 5f)) * e.fslope(), rand.random(0f, 180f) * e.fslope());
			Drawf.light(e.x, e.y, 16f, AstraPal.astraFront, 0.6f * e.fout());
		});

		e.scaled(30, c -> {
			float fade = c.foutpowdown();
			Draw.color(AstraPal.astraBack, AstraPal.astraFront, AstraPal.astraBack, c.fin());
			Lines.stroke(6f * c.fslope());
			Lines.poly(e.x, e.y, 6, rad * fade, fade * 5 * 60f);
			Lines.stroke(3f * c.fslope());
			Lines.poly(e.x, e.y, 6, (rad - 25f) * fade, fade * 5 * 60f);
		});
	}),

	blastMine = new MultiEffect(
		new Effect(40f, e -> {
			float rad = AstraBlocks.blastMine.destroyBullet.splashDamageRadius;

			Draw.color(Color.gray);
			Angles.randLenVectors(e.id, 13, (rad * 1.2f) * e.finpow(), (x, y) -> {
				Fill.circle(e.x + x, e.y + y, 6f * e.fout());
			});

			Draw.color(Pal.blastAmmoFront, Pal.blastAmmoBack, e.finpow());
			Lines.stroke(3f * e.fout());
			Angles.randLenVectors(e.id + 1, 10, 1f + (rad * 1.5f) * e.fin(), (x, y) -> {
				Lines.lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), 8f * e.fout());
				Drawf.light(e.x, e.y, 20f, Pal.blastAmmoFront, 0.6f * e.fout());
			});

			e.scaled(18f, i -> {
				Draw.color(Pal.blastAmmoFront, Pal.blastAmmoBack, i.fin());
				Lines.stroke(8f * i.fout());
				Lines.circle(e.x, e.y, 2f + i.fin() * rad);
			});
		}),
		FlareFx.crossFlare(Pal.blastAmmoFront, Pal.blastAmmoBack, 1.5f, 2f, 25f)
	),

	giantMine = new Effect(60f, e -> {
		float rad = AstraBlocks.giantMine.destroyBullet.splashDamageRadius;

		rand.setSeed(e.id);

		Draw.color(Color.gray);
		Angles.randLenVectors(e.id, 18, (rad * 1.2f) * e.finpow(), (x, y) -> {
			Fill.circle(e.x + x, e.y + y, rand.random(6f, 10f) * e.fout());
		});

		Draw.color(Pal.blastAmmoFront, Pal.blastAmmoBack, e.finpow());
		Lines.stroke(5f * e.fout());
		Angles.randLenVectors(e.id + 1, 16, 1f + (rad * 1.5f) * e.fin(), (x, y) -> {
			Lines.lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), 10f * e.fout());
			Drawf.light(e.x, e.y, 20f, Pal.blastAmmoFront, 0.6f * e.fout());
		});

		Draw.color(AstraPal.fireBulletFront, Pal.blastAmmoFront, e.finpow());
		Angles.randLenVectors(e.id + 1, 8, 1f + (rad * 1.5f) * e.fin(), (x, y) -> {
			Drawf.tri(e.x, e.y, 15f * e.fout(), (rad / 1.5f), rand.random(0f, 360f));
			Drawf.light(e.x, e.y, 20f, AstraPal.fireBulletFront, 0.6f * e.fout());
		});

		e.scaled(26f, i -> {
			Draw.color(Pal.blastAmmoFront, Pal.blastAmmoBack, i.fin());
			Lines.stroke(8f * i.fout());
			Lines.circle(e.x, e.y, 2f + rad * i.fin());
		});
	}),

	fragMine = new Effect(40f, e -> {
		float rad = AstraBlocks.fragMine.destroyBullet.splashDamageRadius;

		Draw.color(Color.gray);
		Angles.randLenVectors(e.id, 13, (rad * 1.2f) * e.finpow(), (x, y) -> {
			Fill.circle(e.x + x, e.y + y, 5f * e.fout());
		});

		e.scaled(20f, c -> {
			rand.setSeed(c.id);

			Draw.color(Pal.plastaniumFront, Pal.plastaniumBack, c.finpow());
			Angles.randLenVectors(c.id + 1, 10, 1f + (rad * 1.5f) * c.fin(), (x, y) -> {
				Fill.square(c.x + x, c.y + y, rand.random(2f, 6f) * c.fout(), rand.random(0f, 180f));
				Drawf.light(c.x, c.y, 16f, Pal.plastaniumFront, 0.6f * c.fout());
			});
		});

		e.scaled(18f, i -> {
			Draw.color(Pal.plastaniumFront, Pal.plastaniumBack, i.fin());
			Lines.stroke(8f * i.fout());
			Lines.circle(e.x, e.y, 1.5f + rad * i.fin());
		});
	}),

	largeFragMine = new Effect(60f, e -> {
		float rad = AstraBlocks.largeFragMine.destroyBullet.splashDamageRadius;

		rand.setSeed(e.id);

		Draw.color(Color.gray);
		Angles.randLenVectors(e.id, 15, (rad * 1.2f) * e.finpow(), (x, y) -> {
			Fill.circle(e.x + x, e.y + y, rand.random(6f, 12f) * e.fout());
		});

		e.scaled(20f, c -> {
			rand.setSeed(c.id);
			Draw.color(Pal.plastaniumFront, Pal.plastaniumBack, c.fin());
			Lines.stroke(5f * c.fout());
			Angles.randLenVectors(c.id + 1, 14, 1f + (rad * 1.5f) * c.fin(), (x, y) -> {
				Fill.square(c.x + x, c.y + y, rand.random(6f, 10f) * c.fout(), rand.random(0f, 180f));
				Drawf.light(c.x, c.y, 20f, Pal.blastAmmoFront, 0.6f * c.fout());
			});
		});

		e.scaled(25f, i -> {
			Draw.color(Pal.plastaniumFront, Pal.plastaniumBack, i.fin());
			Lines.stroke(8f * i.fout());
			Lines.circle(e.x, e.y, 1.5f + rad * i.fin());
		});
	}),

	surgeMine = new Effect(40f, e -> {
		float rad = AstraBlocks.surgeMine.destroyBullet.splashDamageRadius;

		Draw.color(Pal.surgeAmmoFront);
		Lines.stroke(4f * e.fout());
		Angles.randLenVectors(e.id + 1, 12, 1f + (rad * 2.5f) * e.finpow(), (x, y) -> {
			Lines.lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), 12f * e.fout());
			Drawf.light(e.x, e.y, 20f, Pal.blastAmmoFront, 0.6f * e.fout());
		});

		e.scaled(15f, i -> {
			Draw.color(Pal.surgeAmmoFront, Pal.surgeAmmoBack, i.fin());
			Lines.stroke(8f * i.fout());
			Lines.circle(e.x, e.y, 2f + rad * i.fin());
		});
	}),

	incendiaryMine = new Effect(60, e -> {
		float rad = AstraBlocks.incendiaryMine.destroyBullet.splashDamageRadius + 12f;

		rand.setSeed(e.id);
		Draw.color(Pal.lightPyraFlame, Pal.darkPyraFlame, Pal.darkerGray, e.fin());
		Angles.randLenVectors(e.id + 1, 15, 1f + (rad * 1.5f) * e.finpow(), (x, y) -> {
			Fill.circle(e.x + x, e.y + y, 4f * e.fout());
			Drawf.light(e.x, e.y, 16f, Pal.lightPyraFlame, 0.6f * e.fout());
		});

		e.scaled(18f, i -> {
			Draw.color(Pal.lightPyraFlame, Pal.lightPyraFlame, Pal.darkPyraFlame, i.fin());
			Lines.stroke(8f * i.fout());
			Lines.circle(e.x, e.y, 2f + rad * i.fin());
		});
	}),

	navalExplosion = new Effect(25, e -> {
		float rad = AstraBlocks.navalMine.destroyBullet.splashDamageRadius;
		Draw.color(AstraPal.fireBulletFront, Pal.gray, AstraPal.fireBulletFront, e.fslope());
		Lines.stroke(8f * e.fslope());
		Lines.circle(e.x, e.y, 3f + rad * e.fslope());
	}),

	navalMineShockwave = new Effect(120, e -> {
		float rad = AstraBlocks.navalMine.destroyBullet.splashDamageRadius;
		Draw.color(AstraPal.waterWaveLightest, AstraPal.waterWaveLight, AstraPal.waterWave, e.fin());
		Draw.alpha(e.fout());
		Lines.stroke(8f * e.fout());
		Lines.circle(e.x, e.y, 50f * e.fin());

		rand.setSeed(e.id);
		Draw.color(Color.white, AstraPal.waterWaveLightest, AstraPal.waterWave, e.fin());
		Draw.alpha(e.fout());
		Angles.randLenVectors(e.id, 16, (rad * 1.5f) * e.fin(), (x, y) -> {
			Fill.circle(e.x + x, e.y + y, rand.random(6f, 20f) * e.fout());
		});
	}),

	navalMine = new MultiEffect(navalMineShockwave, navalExplosion),

	fireShootShotgun = new Effect(20f, e -> {
		Draw.color(Pal.lightPyraFlame, Pal.darkerGray, e.finpow());
		Angles.randLenVectors(e.id, 2, 25f * e.finpow(), e.rotation, 7f, (x, y) -> {
			Fill.circle(e.x + x, e.y + y, 0.2f + 2f * e.fout());
			Drawf.light(e.x, e.y, 3f, Pal.lightFlame, 0.8f + e.fout());
		});

		e.scaled(DEFAULT_LIFETIME, c -> {
			Draw.color(Pal.lighterOrange, Pal.lightOrange, c.fin());
			float w = 6f * c.fout();
			Drawf.tri(e.x, e.y, w, 15f * c.fout(), c.rotation);
			Drawf.tri(e.x, e.y, w, 3f * c.fout(), c.rotation + 180f);
		});
	}),

	fireShoot = new MultiEffect(
		new Effect(25f, e -> {
			Draw.color(Pal.lightPyraFlame, Pal.darkerGray, e.finpowdown());
			Angles.randLenVectors(e.id, 6, 25f * e.finpow(), e.rotation, 7f, (x, y) -> {
				Fill.circle(e.x + x, e.y + y, 0.2f + 2f * e.fout());
				Drawf.light(e.x, e.y, 3f, Pal.lightFlame, 0.8f + e.fout());
			});
		}),
		FlareFx.energyFlare(Pal.lightPyraFlame, Pal.darkPyraFlame, Pal.darkFlame)
	),

	fireShootLarge = new MultiEffect(
		new Effect(25f, e -> {
			Draw.color(Color.lightGray, Color.gray, e.finpowdown());
			Angles.randLenVectors(e.id, 6,  14f * e.finpow(), e.rotation, 10f, (x, y) -> {
				Fill.circle(e.x + x, e.y + y, 0.2f + 2f * e.fout());
			});

			Draw.color(Pal.lightPyraFlame, Pal.darkerGray, e.finpowdown());
			Angles.randLenVectors(e.id, 10, 25f * e.finpow(), e.rotation, 18f, (x, y) -> {
				Fill.circle(e.x + x, e.y + y, 0.2f + 2f * e.fout());
				Drawf.light(e.x, e.y, 3f, Pal.lightFlame, 0.8f + e.fout());
			});
		}),
		FlareFx.energyFlare(Pal.lightPyraFlame, Pal.darkPyraFlame, Pal.darkFlame)
	),

	fireBulletTrailSmall = new Effect(25f, e -> {
		rand.setSeed(e.id);
		float len = rand.random(0.3f, 0.8f);
		float angle = rand.random(360f);
		vec.trns(angle, e.fin() * 10f * len);

		Draw.color(Pal.lightPyraFlame, Pal.darkPyraFlame, Pal.darkerGray, e.fin());
		Draw.alpha(e.foutpowdown());
		Fill.circle(e.x + vec.x, e.y + vec.y, 0.3f + rand.random(0.5f, 1f) * e.fout());
		Drawf.light(e.x, e.y, 20f, Pal.lightPyraFlame, 0.8f + e.foutpowdown());
	}).layer(Layer.bullet - 0.01f),

	fireBulletTrail = new Effect(25f, e -> {
		rand.setSeed(e.id);
		float len = rand.random(0.3f, 0.8f);
		float angle = rand.random(360f);
		vec.trns(angle, e.fin() * 10f * len);

		Draw.color(Pal.lightPyraFlame, Pal.darkPyraFlame, Pal.darkerGray, e.fin());
		Draw.alpha(e.foutpowdown());
		Fill.circle(e.x + vec.x, e.y + vec.y, 0.4f + rand.random(1f, 2f) * e.fout());
		Drawf.light(e.x, e.y, 20f, Pal.lightPyraFlame, 0.8f + e.foutpowdown());
	}).layer(Layer.bullet - 0.01f),

	fireBulletHit = new Effect(20, e -> {
		rand.setSeed(e.id);

		Draw.color(Pal.lightPyraFlame, Pal.darkPyraFlame, e.fin());
		Angles.randLenVectors(e.id, 5, e.fin() * 8f, (x, y) -> {
			Fill.circle(e.x + x, e.y + y, 2f * e.foutpowdown());
			Drawf.light(e.x, e.y, 3f, Pal.lightFlame, 0.8f * e.fout());
		});
	}),

	fireBulletHitLarge = new Effect(25, e -> {
		rand.setSeed(e.id);

		Draw.color(Pal.lightPyraFlame, Pal.darkPyraFlame, e.fin());
		Angles.randLenVectors(e.id, 6, e.fin() * 16f, (x, y) -> {
			Fill.circle(e.x + x, e.y + y, 0.2f + 4f * e.foutpowdown());
			Drawf.light(e.x, e.y, 3f, Pal.lightFlame, 0.8f * e.fout());
		});
	}),

	iceBulletTrail = new Effect(100f, e -> {
		rand.setSeed(e.id);
		float len = rand.random(0.3f, 1f);
		float angle = rand.random(360f);
		vec.trns(angle, e.fin() * 10f * len);

		Draw.color(AstraPal.freezeMist, AstraPal.freezeFront, e.finpowdown());
		Draw.alpha(rand.random(0.3f, 0.8f) * e.fout());
		Fill.circle(e.x + vec.x, e.y + vec.y, 0.6f + rand.random(2f, 6f) * e.foutpowdown());
		Drawf.light(e.x, e.y, 15f, AstraPal.freezeBack, 0.8f * e.foutpowdown());
	}),

	iceShoot = new Effect(60f, e -> {
		rand.setSeed(e.id);

		Draw.color(AstraPal.freezeMist, AstraPal.freezeFront, e.finpowdown());
		Draw.alpha(rand.random(0.3f, 0.8f) * e.fout());
		Angles.randLenVectors(e.id, 12, 30f * e.finpow(), e.rotation, 30f, (x, y) -> {
			Fill.circle(e.x + x, e.y + y, e.foutpowdown() * rand.random(3f, 5f));
		});

		e.scaled(40f, c -> {
			rand.setSeed(e.id);
			Draw.color(AstraPal.freezeFront, AstraPal.freezeBack, c.foutpowdown());
			Angles.randLenVectors(e.id, 5, 40f * e.finpow(), e.rotation, 30, (x, y) -> {
				Fill.poly(e.x + x, e.y + y, 5, rand.random(1f, 3f) * c.foutpowdown(), rand.random(0f, 180f));
				Drawf.light(e.x, e.y, 20f, AstraPal.freezeMist, 0.6f * c.fout());
			});
		});

		e.scaled(30, c -> {
			Draw.color(AstraPal.freezeFront, AstraPal.freezeBack, e.fout());
			float triW = 6f;
			for (int i : Mathf.signs) {
				Drawf.tri(e.x, e.y, 6f * c.fout(), 9f * c.fout(), e.rotation + 40f * i);
			}
			Drawf.tri(e.x, e.y, triW * c.fout(), 15f * c.fout(), e.rotation);
			Drawf.tri(e.x, e.y, triW * c.fout(), 7f * c.fout(), e.rotation + 180f);

			Draw.color(AstraPal.freezeMist, AstraPal.freezeFront, e.fout());
			Drawf.tri(e.x, e.y, triW * c.fout(), 10f * c.fout(), e.rotation);
			Drawf.tri(e.x, e.y, triW * c.fout(), 4f * c.fout(), e.rotation + 180f);
		});
	}),

	icyBurst = new MultiEffect(
		new Effect(100f, e -> {
			float rad = 16f;
			rand.setSeed(e.id);
			Draw.color(AstraPal.freezeFront, AstraPal.freezeBack, e.fin());
			e.scaled(60f, i -> {
				Lines.stroke(6f * i.fout());
				Lines.circle(e.x, e.y, 2f + i.fin() * 10);
			});

			Lines.stroke(3f * e.fout());
			Angles.randLenVectors(e.id + 1, 5, 1f + (rad * 1.5f) * e.fin(), (x, y) -> {
				Fill.poly(e.x + x, e.y + y, 5, rand.random(1f, 4f) * e.foutpowdown(), rand.random(0f, 180f));
				Drawf.light(e.x, e.y, 20f, AstraPal.freezeMist, 0.5f * e.fout());
			});

			Draw.color(AstraPal.freezeMist, AstraPal.freezeFront, e.finpowdown());
			Draw.alpha(rand.random(0.3f, 0.8f) * e.fout());
			Angles.randLenVectors(e.id, 14, (rad * 1.2f) * e.finpow(), (x, y) -> {
				Fill.circle(e.x + x, e.y + y, rand.random(3f, 6f) * e.foutpowdown());
			});
			Drawf.light(e.x, e.y, 4f, AstraPal.freezeBack, e.fout());
		}),
		snowFlake(AstraPal.freezeFront, AstraPal.freezeBack, 0.5f)
	),

	// TODO: Chemical Burn Effects need more testing. This is all just theory for now.
	chemicalBurn = new Effect(35f, e -> {
		e.scaled(15f, c -> {
			rand.setSeed(c.id);
			Draw.color(AstraPal.lightChemFire, AstraPal.darkChemFire, c.fout());
			Angles.randLenVectors(e.id, rand.random(1, 3), 15f * c.fin(), (x, y) -> {
				Fill.circle(e.x + x, e.y + y, 0.2f + rand.random(1f, 2f) * c.foutpowdown());
				Drawf.light(e.x, e.y, 3f, AstraPal.lightChemFire, 0.8f + c.fin());
			});
		});

		Draw.color(AstraPal.lightChemFire, AstraPal.darkChemFire, AstraPal.darkerChemFire, e.fin());
		Angles.randLenVectors(e.id, 3, 2f + e.fin() * 7f, (x, y) -> {
			Fill.circle(e.x + x, e.y + y, 0.1f + 1.4f * e.fout());
			Drawf.light(e.x, e.y, 3f, AstraPal.darkChemFire, 0.8f + e.fin());
		});
	}),

	chemicalBurnShoot = new MultiEffect(
		new Effect(25f, e -> {
			Draw.color(AstraPal.lightChemFire, AstraPal.darkChemFire, AstraPal.darkerChemFire, e.fin());
			Angles.randLenVectors(e.id, 6, 25f * e.finpow(), e.rotation, 7f, (x, y) -> {
				Fill.circle(e.x + x, e.y + y, 0.2f + 2f * e.fout());
				Drawf.light(e.x, e.y, 3f, AstraPal.lightChemFire, 0.8f + e.fout());
			});
		}),
		FlareFx.energyFlare(AstraPal.lightChemFire, AstraPal.darkChemFire, AstraPal.darkerChemFire)
	),

	chemicalBurnShootLarge = new MultiEffect(
		new Effect(20f, e -> {
			Draw.color(Color.lightGray, Color.gray, e.finpow());
			Angles.randLenVectors(e.id, 5, 19f * e.finpow(), e.rotation, 10f, (x, y) -> {
				Fill.circle(e.x + x, e.y + y, 0.2f + 2f * e.fout());
			});

			Draw.color(AstraPal.lightChemFire, AstraPal.darkChemFire, AstraPal.darkerChemFire, e.fin());
			Angles.randLenVectors(e.id, 6, 25f * e.finpow(), e.rotation, 18f, (x, y) -> {
				Fill.circle(e.x + x, e.y + y, 0.2f + 2f * e.fout());
				Drawf.light(e.x, e.y, 3f, AstraPal.lightChemFire, 0.8f + e.fout());
			});
		}),
		FlareFx.energyFlare(AstraPal.lightChemFire, AstraPal.darkChemFire, AstraPal.darkerChemFire)
	),

	chemicalBurnTrail = new Effect(25f, e -> {
		e.scaled(15f, c -> {
			rand.setSeed(c.id);
			Draw.color(AstraPal.lightChemFire, AstraPal.darkChemFire, c.fout());
			Angles.randLenVectors(e.id, rand.random(1, 3), 15f * c.fin(), (x, y) -> {
				Fill.circle(e.x + x, e.y + y, 0.2f + rand.random(1f, 2f) * c.foutpowdown());
				Drawf.light(e.x, e.y, 3f, AstraPal.lightChemFire, 0.8f + c.fin());
			});
		});

		rand.setSeed(e.id);
		vec.trns(rand.random(360f), e.fin() * 10f * rand.random(0.3f, 0.8f));

		Draw.color(AstraPal.lightChemFire, AstraPal.darkChemFire, AstraPal.darkerChemFire, e.fin());
		Draw.alpha(e.foutpowdown());
		Fill.circle(e.x + vec.x, e.y + vec.y, 0.4f + rand.random(1f, 2f) * e.fout());
		Drawf.light(e.x, e.y, 15f, AstraPal.lightChemFire, 0.8f * e.foutpowdown());
	}).layer(Layer.bullet - 0.01f),

	chemicalBurnHitLarge = new Effect(25, e -> {
		e.scaled(20f, c -> {
			rand.setSeed(c.id);
			Draw.color(AstraPal.lightChemFire, AstraPal.darkChemFire, c.fout());
			Angles.randLenVectors(e.id, rand.random(3, 8), 30f * c.fin(), (x, y) -> {
				Fill.circle(e.x + x, e.y + y, c.foutpowdown() * rand.random(1.8f, 3.3f));
				Drawf.light(e.x, e.y, 4f, AstraPal.lightChemFire, 0.8f + c.fin());
			});
		});

		rand.setSeed(e.id);
		Draw.color(AstraPal.lightChemFire, AstraPal.darkChemFire, e.fin());
		Angles.randLenVectors(e.id, 5, 14f * e.fin(), (x, y) -> {
			Fill.circle(e.x + x, e.y + y, 0.2f + 4f * e.foutpowdown());
			Drawf.light(e.x, e.y, 3f, AstraPal.lightChemFire, 0.8f + e.fout());
		});
	}),

	// TODO: Accidental creation, gotta save and refine it for later.
	magneticTrail = new Effect(15f, e -> {
		rand.setSeed(e.id);
		Draw.color(AstraPal.astraBack, AstraPal.astraFront, e.fin());
		Angles.randLenVectors(e.id, rand.random(3), 25f * e.foutpowdown(), 18f, (x, y) -> {
			Fill.circle(e.x + x, e.y + y, 0.2f + rand.random(1.5f, 3f) * e.fin());
			Drawf.light(e.x, e.y, 3f, AstraPal.astraFront, 0.8f + e.fout());
		});
	});

	// region SHOOT SMOKE EFFECTS

	public static Effect rocketSmoke() {
		return rocketSmoke(1f);
	}

	public static Effect rocketSmoke(float scale) {
		return rocketSmoke(16, scale);
	}

	public static Effect rocketSmoke(int smokeCount, float scale) {
		return new Effect(70f, e -> {
			rand.setSeed(e.id);
			for (int i = 0; i < smokeCount; i++) {
				vec.trns(e.rotation + rand.range(25f * scale), rand.random((40f * scale) * e.finpow()));
				e.scaled(e.lifetime * rand.random(0.3f, 1f), c -> {
					Draw.color(Pal.lightOrange, Color.gray, c.fin());
					Fill.circle(e.x + vec.x, e.y + vec.y, 0.1f + (4f * scale) * c.fout());
				});
			}
			for (int i = 0; i < smokeCount; i++) {
				vec.trns((e.rotation + 180f) + rand.range(15f * scale), rand.random((25f * scale) * e.finpow()));
				e.scaled(e.lifetime * rand.random(0.3f, 1f), c -> {
					Draw.color(Pal.lightOrange, Color.gray, c.fin());
					Fill.circle(e.x + vec.x, e.y + vec.y, 0.1f +(4f * scale) * c.fout());
				});
			}
		}).followParent(false);
	}

	public static Effect hoverTrail() {
		return hoverTrail(7f, 22f);
	}

	public static Effect hoverTrail(float rad, float lifetime) {
		return new Effect(lifetime, e -> {
			if (!(e.data instanceof Unit unit)) return;

			Draw.color(unit.team().color);
			Lines.stroke((rad * 0.3f) * e.fout());
			Lines.poly(e.x, e.y, 4, 2f + (rad - 2f) * e.fin(), unit.rotation);
		}).layer(Layer.groundUnit - 1f).followParent(false).rotWithParent(false);
	}

	public static Effect electroTrail() {
		return new Effect(20f, e -> {
			Draw.color(Color.white, e.color, e.fin());
			Lines.stroke(0.6f + e.fout() * 1.7f);
			rand.setSeed(e.id);

			for(int i = 0; i < 2; i++){
				float rot = e.rotation + rand.range(15f) + 180f;
				vec.trns(rot, rand.random(e.fin() * 45f));
				Lines.lineAngle(e.x + vec.x, e.y + vec.y, rot, e.fout() * rand.random(3f, 12f) + 1.5f);
			}
		}).layer(Layer.flyingUnitLow - 1f);
	}

	// region EXPLOSION EFFECTS

	// TODO make dynamicExplosion default values scale to splashDamageRadius
	/** See {@link #dynamicExplosion(Color, Color, float, float, float, int, int, boolean)}. */
	public static Effect dynamicExplosion(BasicBulletType b) {
		return dynamicExplosion(b, (int)(10 + b.splashDamageRadius / 10f), (int)(10 + b.splashDamageRadius / 10f));
	}

	/** See {@link #dynamicExplosion(Color, Color, float, float, float, int, int, boolean)}. */
	public static Effect dynamicExplosion(BasicBulletType b, int smokeDensity) {
		return dynamicExplosion(b.frontColor, b.backColor, b.splashDamageRadius, (int)(10 + b.splashDamageRadius / 10f), smokeDensity, b.fragBullet != null);
	}

	/** See {@link #dynamicExplosion(Color, Color, float, float, float, int, int, boolean)}. */
	public static Effect dynamicExplosion(BasicBulletType b, int bitDensity, int smokeDensity) {
		return dynamicExplosion(b.frontColor, b.backColor, b.splashDamageRadius, bitDensity, smokeDensity, b.fragBullet != null);
	}

	/** See {@link #dynamicExplosion(Color, Color, float, float, float, int, int, boolean)}. */
	public static Effect dynamicExplosion(Color lightColor, Color darkColor, float rad) {
		return dynamicExplosion(lightColor, darkColor, rad, false);
	}

	/** See {@link #dynamicExplosion(Color, Color, float, float, float, int, int, boolean)}. */
	public static Effect dynamicExplosion(Color lightColor, Color darkColor, float rad, boolean squareBits) {
		return dynamicExplosion(lightColor, darkColor, rad, (int)(10 + rad / 10f), (int)(10 + rad / 10f), squareBits);
	}

	/** See {@link #dynamicExplosion(Color, Color, float, float, float, int, int, boolean)}. */
	public static Effect dynamicExplosion(Color lightColor, Color darkColor, float rad, int bitDensity, int smokeDensity, boolean squareBits) {
		return dynamicExplosion(lightColor, darkColor, rad, EXPLOSION_LIFETIME, bitDensity, smokeDensity, squareBits);
	}

	/** Standard dynamicExplosion(). Scales to bullet splash radius.
	 * @param circleSize - used for wave stroke and smoke size.
	 * @param bitDensity - amount of sparks/squares.
	 * @param smokeDensity - amount of smoke particles.
	 * @param squareBits - if true then bits are squares, otherwise sparks.
	 * */
	public static Effect dynamicExplosion(Color lightColor, Color darkColor, float rad, float lifetime, int bitDensity, int smokeDensity, boolean squareBits) {
		return new Effect(lifetime, e -> {
			boolean cond = rad >= 40f;
			float circleSize = cond ? (8f + (rad / 20f)) : 8f;
			if (smokeDensity > 0) {
				rand.setSeed(e.id);
				Draw.color(Color.gray);
				Angles.randLenVectors(e.id, smokeDensity, (rad * 1.2f) * e.finpow(), (x, y) -> {
					Fill.circle(e.x + x, e.y + y, rand.random(circleSize, circleSize * 1.5f) * e.fout());
				});
			}

			float bitLife = cond ? (20f + Mathf.floor(rad / 20f)) : 20f;
			e.scaled(bitLife, c -> {
				if (squareBits) {
					rand.setSeed(c.id);
					Draw.color(lightColor, darkColor, c.finpowdown());
					Angles.randLenVectors(c.id + 1, bitDensity, 1f + (rad * 1.3f) * c.fin(), (x, y) -> {
						Fill.square(c.x + x, c.y + y, rand.random(4f, 7f) * c.fout(), rand.random(0f, 180f));
						Drawf.light(c.x, c.y, 15f, lightColor, 0.6f * c.fout());
					});
				} else {
					Draw.color(lightColor, darkColor, c.finpowdown());
					Lines.stroke((3f + (cond ? rad / 30f : 0f)) * c.fout());
					Angles.randLenVectors(c.id + 1, bitDensity, 1f + (rad * 1.5f) * c.fin(), (x, y) -> {
						Lines.lineAngle(c.x + x, c.y + y, Mathf.angle(x, y), 8f * c.fout());
						Drawf.light(c.x, c.y, 15f, lightColor, 0.6f * c.fout());
					});
				}
			});

			float waveLife = cond ? (15f + Mathf.floor(rad / 20f)) : 12f;
			e.scaled(waveLife, i -> {
				Draw.color(lightColor, darkColor, i.fin());
				Lines.stroke(circleSize * i.fout());
				Lines.circle(e.x, e.y, 2f + rad * i.fin());
				if (cond) { // Second inner wave when radius >= 40f
					Draw.color(lightColor, darkColor, i.fin());
					Lines.stroke((circleSize * 0.75f) * i.fout());
					Lines.circle(e.x, e.y, 2f + (rad / 2f) * i.fin());
				}
			});
		});
	}

	public static Effect dynamicBombExplosion(BasicBulletType b) {
		return dynamicBombExplosion(b.frontColor, b.backColor, b.splashDamageRadius);
	}

	public static Effect dynamicBombExplosion(BasicBulletType b, int triBits) {
		return dynamicBombExplosion(b.frontColor, b.backColor, b.splashDamageRadius);
	}

	public static Effect dynamicBombExplosion(Color lightColor, Color darkColor, float rad) {
		return dynamicBombExplosion(lightColor, darkColor, rad, 5);
	}

	public static Effect dynamicBombExplosion(Color lightColor, Color darkColor, float rad, int triBits) {
		return dynamicBombExplosion(lightColor, darkColor, rad, EXPLOSION_LIFETIME, triBits, 6);
	}

	public static Effect dynamicBombExplosion(Color lightColor, Color darkColor, float rad, float lifetime, int triBits, int smokeDensity) {
		return new Effect(lifetime, e -> {
			boolean cond = rad >= 40f;
			float circleSize = cond ? (8f + (rad / 20f)) : 8f;
			float randSize = 0.1f;
			float fin = e.fin()  * rand.random(1f - randSize, 1f);

			if (smokeDensity > 0) {
				rand.setSeed(e.id + 1);
				Draw.color(Color.gray);
				Angles.randLenVectors(e.id, smokeDensity, (rad * 1.2f) * e.finpow(), (x, y) -> {
					Fill.circle(e.x + x, e.y + y, rand.random(circleSize, circleSize * 1.8f) * e.fout());
				});
			}

			Draw.color(lightColor, darkColor, e.fin());
			rand.setSeed(e.id);
			for(int i = 0; i < triBits; i++){
				float angle = rand.random(360f);
				float len = rand.random(10f, 15f);
				float width = rand.random(7f, 12f);
				Tmp.v1.trns(angle, circleSize);

				for(int s : Mathf.signs){
					Drawf.tri(e.x + Tmp.v1.x, e.y + Tmp.v1.y, width * e.fout(), 8f + (len * e.fout()), angle + 90f + s * 90f);
				}
			}

			rand.setSeed(e.id + 1);
			for(int i = 0; i < triBits; i++){
				float randomPos = rand.random(0.9f, 1.1f);
				float angle = rand.random(360f);
				float len = rand.random(8f, 18f) * e.fin();
				float width = rand.random(6f, 12f) * 1.5f * e.fout();
				float triRad = rad * e.finpow();
				float dist = 8f + triRad * rand.random(0.8f, 1.4f);
				Tmp.v1.trns(angle, triRad);

				for(int s : Mathf.signs){
					Drawf.tri(e.x + Angles.trnsx(angle, dist) - Tmp.v1.x / 2, e.y + Angles.trnsy(angle, dist) * randomPos - Tmp.v1.y * randomPos / 2, width, len, angle + 90f + s * 90f);
				}
			}

			float waveLife = cond ? (15f + Mathf.floor(rad / 20f)) : 12f;
			e.scaled(waveLife, i -> {
				Draw.color(lightColor, darkColor, i.fin());
				Draw.alpha(i.foutpowdown());
				Lines.stroke(circleSize * i.finpowdown());
				Lines.circle(e.x, e.y, 2f + rad * i.fin());
				if (cond) {
					Draw.color(lightColor, darkColor, i.fin());
					Lines.stroke((circleSize * 0.75f) * i.fout());
					Lines.circle(e.x, e.y, 2f + (rad / 2f) * i.fin());
				}
			});
		});
	}

	/** See {@link #dynamicBurst(Color, Color, float, int)}. */
	public static Effect dynamicBurst(BasicBulletType b) {
		return dynamicBurst(b.frontColor, b.backColor, 1f);
	}

	/** See {@link #dynamicBurst(Color, Color, float, int)}. */
	public static Effect dynamicBurst(BasicBulletType b, float scale) {
		return dynamicBurst(b.frontColor, b.backColor, scale);
	}

	/** See {@link #dynamicBurst(Color, Color, float, int)}. */
	public static Effect dynamicBurst(Color lightColor, Color darkColor) {
		return dynamicBurst(lightColor, darkColor, 1f);
	}

	/** See {@link #dynamicBurst(Color, Color, float, int)}. */
	public static Effect dynamicBurst(Color lightColor, Color darkColor, float scale) {
		float rad = 12f * scale;
		return dynamicBurst(lightColor, darkColor, rad <= 24f ? 20f : (20f + (rad / 6f)), rad, Math.round(6f * scale));
	}

	/** Non scaling explosion effect. Used for non-splash damage explosions. */
	public static Effect dynamicBurst(Color lightColor, Color darkColor, float lifetime, float rad, int bitDensity) {
		return new Effect(lifetime, e -> {
			e.scaled((lifetime * 0.75f), i -> {
				Draw.color(lightColor, darkColor, i.fin());
				Lines.stroke(6f * i.fout());
				Lines.circle(e.x, e.y, 2f + rad * i.fin());
			});

			Draw.color(lightColor);
			Lines.stroke(3f * e.fout());
			Angles.randLenVectors(e.id + 1, bitDensity, 1f + (rad * 1.5f) * e.fin(), (x, y) -> {
				Lines.lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), 8f * e.fin());
				Drawf.light(e.x, e.y, 20f, lightColor, 0.6f * e.fout());
			});
		});
	}

	public static Effect smokeScreen(float smokeRad) {
		return new Effect(140, 200f, b -> {
			float intensity = 6.8f;
			float baseLifetime = 80f + intensity * 11f;
			b.lifetime = 50f + intensity * 65f;

			Draw.color(AstraPal.smokeScreen);
			Draw.alpha(0.8f);
			for (int i = 0; i < 4; i++) {
				Fx.rand.setSeed(b.id * 2L + i);
				float lenScl = Fx.rand.random(0.4f, 1f);
				final int fi = i - 1;
				b.scaled(b.lifetime * lenScl, e -> Angles.randLenVectors(e.id + fi, e.fin(Interp.pow10Out), (int)(2.9f * intensity), smokeRad * intensity, (x, y, in, out) -> {
					float fout = e.fout(Interp.pow5Out) * Fx.rand.random(0.5f, 1f);
					float rad = fout * ((2f + intensity) * 2.35f);

					Fill.circle(e.x + x, e.y + y, rad);
				}));
			}

			b.scaled(baseLifetime, e -> {
				Draw.color(AstraPal.smokeScreen, Color.white, e.fin());
				e.scaled(5 + intensity * 2f, i -> {
					Lines.stroke((3.1f + intensity / 5f) * i.fout());
					Lines.circle(e.x, e.y, (3f + i.fin() * 14f) * intensity);
				});
			});
		}).layer(Layer.effect + 1f);
	}

	// region TURRET SHOOT EFFECTS

	/** See {@link #railgunShoot(BasicBulletType)}. */
	public static Effect railgunShoot(BasicBulletType b) {
		return new MultiEffect(
			new Effect(24f, e -> {
				Draw.color(b.frontColor, b.backColor, e.fin());
				Lines.stroke(0.7f + 1.3f * e.fout());
				Angles.randLenVectors(e.id, 10, 41f * e.fin(), e.rotation, 10f, (x, y) -> {
					Lines.lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), 0.5f + 16f * e.foutpowdown());
				});

				Draw.color(b.frontColor);
				Lines.stroke(e.fout());
				Angles.randLenVectors(e.id, 10, 55f * e.fin(), e.rotation, 7f, (x, y) -> {
					Lines.lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), 0.5f + 18f * e.fout());
				});

				e.scaled(10f, c -> {
					Draw.color(b.frontColor, b.backColor, e.fin());
					Lines.stroke(0.2f + 2f * c.fout());
					Lines.circle(c.x, c.y, 30f * c.fin());
				});
				Drawf.light(e.x, e.y, 20f, b.backColor, 0.9f * e.fout());
			}),
			FlareFx.serratedFlare(b.frontColor, b.backColor)
		);
	}

	/** See {@link #mortarShoot(BasicBulletType, int, int, float, float)}. */
	public static Effect mortarShoot(BasicBulletType b) {
		return mortarShoot(b, 2f);
	}


	public static Effect mortarShoot(BasicBulletType b, float flareScale) {
		return mortarShoot(b, 16, 7, 22f, flareScale);
	}

	public static Effect mortarShoot(BasicBulletType b, int smokeDensity, int squareDensity, float smokeRange, float flareScale) {
		return new MultiEffect(
			new Effect(35f, e -> {
				Draw.color(Pal.lightOrange, Color.gray, e.fin());
				Angles.randLenVectors(e.id, smokeDensity, 29f * e.finpow(), e.rotation, smokeRange, (x, y) -> {
					Fill.circle(e.x + x, e.y + y, 0.1f + 4f * e.fout());
				});

				rand.setSeed(e.id);
				Draw.color(b.frontColor, b.backColor, e.fin());
				Angles.randLenVectors(e.id + 1, 7, 35f * e.finpow(), e.rotation, smokeRange * 1.5f, (x, y) -> {
					Fill.square(e.x + x, e.y + y, 3.2f * e.fout(), rand.random(0f, 180f));
					Drawf.light(e.x, e.y, 12f, b.frontColor, 0.6f * e.fout());
				});

				e.scaled( 10f, c -> {
					Draw.color(b.frontColor, b.backColor, e.fin());
					Lines.stroke(0.2f + 2f * c.fout());
					Lines.circle(e.x, e.y, 18f * c.fin());
				});
			}),
			FlareFx.colorFlare(b.frontColor, b.backColor, flareScale)
		);
	}

	/** See {@link #boltTurretShoot(BasicBulletType, boolean, boolean, float)}. */
	public static Effect boltTurretShoot(BasicBulletType b) { return boltTurretShoot(b, 1f); }

	/** See {@link #boltTurretShoot(BasicBulletType, boolean, boolean, boolean)}. */
	public static Effect boltTurretShoot(BasicBulletType b, float flareScale) { return boltTurretShoot(b, false, false, flareScale); }

	/** See {@link #boltTurretShoot(BasicBulletType, boolean, boolean, boolean)}. */
	public static Effect boltTurretShoot(BasicBulletType b, boolean withFire, boolean withShockwave) { return boltTurretShoot(b, withFire, withShockwave, 1f); }

	/** Shoot effect for Bolt.
	 * @param withFire - enable fire shoot effect.
	 * @param withShockwave - enable shockwave effect on shoot.
	 * @param flareScale - colorFlare() size
	 * */
	public static Effect boltTurretShoot(BasicBulletType b, boolean withFire, boolean withShockwave, float flareScale) {
		return new MultiEffect(
			new Effect(25f, e -> {
				boolean specialEffects = withFire || (b.fragBullet != null);
				int smokeDensity = specialEffects ? 7 : 12;
				float smokeRange = specialEffects ? 5f : 8f;

				Draw.color(Color.lightGray, Color.gray, e.fin());
				Angles.randLenVectors(e.id, smokeDensity, 15f * e.finpow(), e.rotation, smokeRange, (x, y) -> {
					Fill.circle(e.x + x, e.y + y, 0.2f + 2f * e.fout());
				});

				if (withFire) {
					Draw.color(Pal.lightPyraFlame, Pal.lightPyraFlame, Pal.darkerGray, e.fin());
					Angles.randLenVectors(e.id, 10, 25f * e.finpow(), e.rotation, 18f, (x, y) -> {
						Fill.circle(e.x + x, e.y + y, 0.2f + 2f * e.fout());
						Drawf.light(e.x, e.y, 3f, Pal.lightFlame, 0.8f + e.fout());
					});
				}

				if (b.fragBullet != null) {
						e.scaled(20, c -> {
						rand.setSeed(c.id);
						Draw.color(b.frontColor, b.backColor, c.fin());
						Angles.randLenVectors(c.id, 4, 28f * c.fin(), c.rotation, 14 * 1.5f, (x, y) -> {
							Fill.square(c.x + x, c.y + y, 2f * c.fout(), rand.random(0f, 180f));
							Drawf.light(c.x, c.y, 16f, b.frontColor, 0.1f + 0.8f * c.fout());
						});
					});
				}

				if (withShockwave) {
					e.scaled(7f, c -> {
						Draw.color(b.frontColor, b.backColor, c.fin());
						Lines.stroke(0.2f + 3f * c.fout());
						Lines.circle(c.x, c.y, 10f * c.fin());
					});
				}
			}),
			FlareFx.colorFlare(b.frontColor, b.backColor, flareScale)
		);
	}

	/** Colored hitEffect for bullets. */
	public static Effect hitColor(BasicBulletType b) {
		return new Effect(15, e -> {
			rand.setSeed(e.id);
			Draw.color(b.frontColor, b.backColor, e.fin());
			if (b.fragBullet != null) {
				Angles.randLenVectors(e.id + 1, 10, 15f * e.fin(), (x, y) -> {
					Fill.square(e.x + x, e.y + y, 2f * e.fout(), rand.random(0f, 180f));
				});
			} else {
				Lines.stroke(0.5f + e.fout());
				Angles.randLenVectors(e.id, 5, 15f * e.fin(), (x, y) -> {
					float ang = Mathf.angle(x, y);
					Lines.lineAngle(e.x + x, e.y + y, ang, 1f + 3f * e.fout());
				});
			}

			e.scaled(7f, c -> {
				Lines.stroke(0.5f + c.fout());
				Lines.circle(e.x, e.y, 5f * c.fin());
			});
			Drawf.light(e.x, e.y, 20f, b.frontColor, 0.6f * e.fout());
		});
	}

	public static Effect hitStar(BasicBulletType b) {
		return hitStar(b, 1f);
	}

	public static Effect hitStar(BasicBulletType b, float starScale) {
		return hitStar(b.frontColor, b.backColor, starScale);
	}

	public static Effect hitStar(Color lightColor, Color darkColor, float starScale) {
		return new MultiEffect(
			new Effect(DEFAULT_LIFETIME, e -> {
				e.scaled(7f, c -> {
					Lines.stroke(0.5f + c.fout());
					Lines.circle(e.x, e.y, 5f * c.fin());
				});
				Drawf.light(e.x, e.y, 20f, lightColor, 0.6f * e.fout());
			}),
			FlareFx.crossFlare(lightColor, darkColor, starScale)
		);
	}

	/** Railgun bolt pierce effect.
	 * @param scale - overall size multiplier.
	 * @param lenScale - triangle length scale.
	 * @param sparks - amount of sparks.
	 * AstraFx.boltPierce(b, 8f, 13f, 20f, 9)
	 * */
	// TODO: remake railgun bolt pierce
	public static Effect boltPierce(BasicBulletType b, float scale, float lenScale, int sparks) {
		return new Effect(24f, e -> {
			e.scaled(10f, c -> {
				Draw.color(b.frontColor, c.fin());
				Lines.stroke(0.2f + 3f * c.fout());
				Lines.circle(c.x, c.y, (20f * scale) * c.fin());
			});

			Draw.color(b.backColor);
			for (int i : Mathf.signs) {
				Drawf.tri(e.x, e.y, (5f * scale) * e.fout(), ((18f * lenScale) * scale) * e.foutpowdown(), e.rotation + 90f * i);
			}

			Draw.color(b.frontColor, e.color, e.fin());
			Lines.stroke(0.7f + 1.3f * e.fout());
			Angles.randLenVectors(e.id, sparks, (50f * scale) * e.fin(), e.rotation, (16f * scale), (x, y) -> {
				Lines.lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), 0.5f + 10f * e.fslope());
			});
		});
	}

	public static Effect hitSniperColor(BasicBulletType b) {
		return hitSniperColor(b.frontColor, b.backColor);
	}

	public static Effect hitSniperColor(Color lightColor, Color darkColor) {
		return new Effect(18f, e -> {
			Draw.color(lightColor, darkColor, e.fin());
			Lines.stroke(0.5f + e.fout());
			Angles.randLenVectors(e.id, 5, 15f * e.fin(), (x, y) -> {
				float ang = Mathf.angle(x, y);
				Lines.lineAngle(e.x + x, e.y + y, ang, 1f + 5f * e.fout());
			});

			float w = 4f * e.fout();
			float l = 20f;
			Drawf.tri(e.x, e.y, w, l, e.rotation);
			Drawf.tri(e.x, e.y, w, l, e.rotation + 180f);
			Drawf.light(e.x, e.y, 20f, lightColor, e.foutpowdown() * 0.7f);
		});
	}

	public static Effect waveColor(BasicBulletType b) {
		return waveColor(b.frontColor, b.backColor);
	}

	public static Effect waveColor(BasicBulletType b, float lifetime, float stroke, float scale) {
		return waveColor(b.frontColor, b.backColor, lifetime, stroke, scale);
	}

	public static Effect waveColor(Color lightColor, Color darkColor) {
		return waveColor(lightColor, darkColor, WAVE_LIFE, WAVE_STROKE, 1f);
	}

	public static Effect waveColor(BasicBulletType b, float stroke, float scale) {
		return waveColor(b.frontColor, b.backColor, WAVE_LIFE, stroke, scale);
	}

	public static Effect waveColor(Color lightColor, Color darkColor, float stroke, float scale) {
		return waveColor(lightColor, darkColor, WAVE_LIFE, stroke, scale);
	}

	public static Effect waveColor(Color lightColor, Color darkColor, float lifetime, float stroke, float scale) {
		return new Effect(lifetime, e -> {
			Draw.color(lightColor, darkColor, e.fin());
			Lines.stroke(stroke * e.fout());
			Lines.circle(e.x, e.y, (5f * scale) * e.fin());
		});
	}

	public static Effect snowFlake(Color lightColor, Color darkColor) {
		return snowFlake(lightColor, darkColor, 1f);
	}

	public static Effect snowFlake(Color lightColor, Color darkColor, float scale) {
		return snowFlake(lightColor, darkColor, scale, 100f);
	}

	public static Effect snowFlake(Color lightColor, Color darkColor, float scale, float lifetime) {
		return new Effect(lifetime, e -> {
			float fade = e.foutpowdown();
			float w = (5f * scale) * fade;

			Draw.color(darkColor);
			Lines.stroke((2.5f * scale) * fade);
			Fill.poly(e.x, e.y, 6, (8f * scale) * fade, e.rotation);
			for (int i = 0; i < 6; i++) {
				float angle = i * 360f / 6 + e.rotation;

				for (int s : Mathf.signs) {
					for (int f = 0; f < 2; f++) {
						vec.trns(angle, ((15f + (5f * f)) * scale) * fade);
						Drawf.tri(e.x + vec.x, e.y + vec.y, (4f * scale) * fade,((13f - (5f * f)) * scale) * fade, angle + 60f * s);
					}
				}
				for (int s : Mathf.signs) {
					vec.trns(angle, (25f * scale) * fade);
					Drawf.tri(e.x + vec.x, e.y + vec.y, w, (8f * scale) * fade, angle + 90f + s * 90f);
				}
			}

			Lines.poly(e.x, e.y, 6, (15f * scale) * fade,  e.rotation);

			Draw.color(lightColor);
			for (int i = 0; i < 6; i++) {
				float angle = i * 360f / 6 + e.rotation;
				vec.trns(angle, (8f * scale) * fade);
				Drawf.tri(e.x + vec.x, e.y + vec.y, (4f * scale) * fade, (30f * scale) * fade, angle);
				Drawf.tri(e.x + vec.x, e.y + vec.y, (4f * scale) * fade, (8f * scale) * fade, angle + 180f);
			}
			Drawf.light(e.x, e.y, 1f, lightColor, e.fout());
		});
	}

	public static Effect pulseTrail(Color pulseColor, Color glowColor, float stroke) {
		return new Effect(40f, e -> {
			for (int i = 0; i < 2; i++) {
				Draw.color(pulseColor);
				Lines.stroke((stroke * 2) * e.foutpowdown());
				Lines.lineAngle(e.x, e.y, e.rotation, 8f * e.fout());
				Draw.color(Color.white);
				Lines.stroke(stroke * e.foutpowdown());
				Lines.lineAngle(e.x, e.y, e.rotation, 8f * e.fout());
			}

			Drawf.light(e.x, e.y, 20f, glowColor, 0.6f * e.fout());
		});
	}
}