package astramod.content;

import arc.math.Mathf;
import arc.util.*;
import mindustry.Vars;
import mindustry.content.*;
import mindustry.entities.*;
import mindustry.entities.effect.MultiEffect;
import mindustry.graphics.*;
import mindustry.type.*;
import astramod.entities.*;
import astramod.graphics.*;
import astramod.type.effect.*;
import astramod.world.meta.*;

import static mindustry.content.StatusEffects.*;

public class AstraStatusEffects {
	public static StatusEffect enraged, reinforced, breached, magnetized, chemicalBurn, irradiated, overcharged;

	public static void load() {
		Log.info("Loading status effects. I'm the never forgetti goblino. I never forget to tell you to wake up, Slash!!! HEHEHEHEHEHEHEHEHEHE");

		slow.show = true;

		// TODO replace the placeholder colors

		enraged = new StatusEffect("enraged") {{
			color = AstraPal.heat;
			damageMultiplier = 1.2f;
			speedMultiplier = 1.4f;
		}};

		reinforced = new ArmorStatusEffect("reinforced") {{
			color = Pal.metalGrayDark;
			applyEffect = AstraFx.applyShield;
			applyColor = Pal.darkerMetal;
			armorModifier = 2f;
			init(() -> opposite(breached));
		}};

		breached = new ArmorStatusEffect("breached") {{
			color = Pal.negativeStat;
			armorModifier = 0f;
			init(() -> opposite(reinforced));
		}};

		magnetized = new ConsStatusEffect("magnetized") {{
			color = AstraItems.magnetite.color.cpy();
			effect = AstraFx.magnetized;
			effectChance = 0.1f;
			parentizeEffect = true;

			speedMultiplier = 0.8f;
			effectStrength = 30f;
			effectRange = 4f * Vars.tilesize;
			effectStat = AstraStat.magneticStrength;
			effectUnit = AstraStatUnit.percentSecond;
			updateEffect = (unit, entry) -> {
				float strength = effectStrength * Time.delta / Time.toSeconds;
				Units.nearby(null, unit.x, unit.y, effectRange, other -> {
					if (unit != other) {
						UnitUtil.attract(other, unit, strength, effectRange);
						unit.impulse(Tmp.v2.scl(-1f));
					}
				});
			};
		}};

		chemicalBurn = new StatusEffect("chemical-burn") {{
			color = AstraItems.lithium.color.cpy();
			damage = 20f / Time.toSeconds;
			transitionDamage = 14f;

			effect = AstraFx.chemicalBurn;

			// TODO visual fx

			init(() -> {
				opposite(freezing);
				affinity(wet, (unit, result, time) -> {
					unit.damagePierce(transitionDamage);
					effect.at(unit.x + Mathf.range(unit.bounds() / 2f), unit.y + Mathf.range(unit.bounds() / 2f));
					result.set(this, Math.min(time + result.time, 300f));
				});
				affinity(tarred, (unit, result, time) -> {
					unit.damagePierce(transitionDamage);
					effect.at(unit.x + Mathf.range(unit.bounds() / 2f), unit.y + Mathf.range(unit.bounds() / 2f));
					result.set(this, Math.min(time + result.time, 300f));
				});

				freezing.opposite(this);
				wet.affinity(this, (unit, result, time) -> result.set(this, result.time + time));
				tarred.affinity(this, (unit, result, time) -> result.set(this, result.time + time));

			});
		}};

		irradiated = new ConsStatusEffect("irradiated") {{
			color = AstraItems.nuclearRod.color.cpy();
			effect = AstraFx.radiate;
			parentizeEffect = true;

			damage = 5f / Time.toSeconds;
			updateEffect = (u, e) -> {
				u.maxHealth = u.health;
				if (u.hitTime < -1f) u.hitTime = 1f;
			};
			removedEffect = u -> u.maxHealth = u.type.health;
		}};

		overcharged = new StackableStatusEffect("overcharged") {{
			applyColor = color = AstraPal.crystalFront;
			parentizeApplyEffect = true;
			tiers = new StatusEffectStack[] {
				new StatusEffectStack("overcharged-1", 100f) {{
					effect = AstraFx.charged1;
					effectChance = 0.05f;
					applyEffect = AstraFx.overcharged1;
					parentizeApplyEffect = true;
				}},
				new StatusEffectStack("overcharged-2", 250f) {{
					effect = AstraFx.charged2;
					effectChance = 0.1f;
					applyEffect = AstraFx.overcharged2;
					parentizeApplyEffect = true;
				}},
				new StatusEffectStack("overcharged-3", 600f) {{
					effect = new MultiEffect(AstraFx.charged3, Fx.lightning);
					effectChance = 0.15f;
					applyEffect = AstraFx.overcharged3;
					parentizeApplyEffect = true;
				}}
			};
			stackDefaults();
		}};
	}
}