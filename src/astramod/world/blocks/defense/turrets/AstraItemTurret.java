package astramod.world.blocks.defense.turrets;

import arc.math.Mathf;
import arc.util.*;
import mindustry.content.*;
import mindustry.entities.*;
import mindustry.entities.bullet.*;
import mindustry.entities.part.*;
import mindustry.world.blocks.defense.turrets.*;
import mindustry.world.draw.*;
import mindustry.world.meta.*;
import astramod.content.*;
import astramod.graphics.*;
import astramod.world.meta.*;

public class AstraItemTurret extends ItemTurret {
	public boolean extraStats = true;
	public int heats = -1;

	public AstraItemTurret(String name) {
		super(name);
		drawer = new DrawTurret("astranium-");
		depositCooldown = 10f;
	}

	@Override public void setStats() {
		super.setStats();
		if (extraStats) {
			stats.replace(Stat.ammo, AstraStatValues.astraAmmo(ammoTypes, name));
		}
	}

	public void addParts(DrawPart... parts) {
		((DrawTurret)drawer).parts.add(parts);
	}

	public void addBarrelParts(boolean drawUnder, float recoil) {
		for (int i = 0; i < recoils; i++) {
			final int f = i;
			addParts(new RegionPart("-barrel-" + (recoils == 2 ? (i == 0 ? "l" : "r") : i)) {{
				progress = PartProgress.recoil;
				weaponIndex = recoilIndex = f;
				under = drawUnder;
				moveY = recoil;
			}});
		}
	}

	public RegionPart addBarrelPart(boolean drawUnder, float recoil) {
		RegionPart barrel = new RegionPart("-barrel") {{
			progress = PartProgress.recoil;
			under = drawUnder;
			moveY = recoil;
		}};
		addParts(barrel);
		return barrel;
	}

	public RegionPart addBarrelPart() {
		return addBarrelPart(false, -1f);
	}

	public void colorFx() { colorFx(1f); }

	public void colorFx(float shootScale) {
		ammoTypes.forEach(e -> {
			if (e.value instanceof BasicBulletType b && (b.hitEffect == Fx.hitBulletSmall || b.hitEffect == Fx.flakExplosion)) {
				b.shootEffect = FlareFx.colorFlare(b, shootScale);
				b.hitColor = b.backColor;
				b.hitEffect = b.despawnEffect = AstraFx.hitColor(b);
			}
		});
	}

	public void artilleryBulletFx() {
		artilleryBulletFx(2f);
	}

	public void artilleryBulletFx(float shootScale) {
		ammoTypes.forEach(e -> {
			if (e.value instanceof BasicBulletType b) {
				if (b.shootEffect == Fx.shootBig) b.shootEffect = AstraFx.mortarShoot(b, shootScale);
				if (b.hitEffect == Fx.flakExplosion) b.hitEffect = AstraFx.dynamicExplosion(b);
				if (b.despawnEffect == Fx.hitBulletSmall) b.despawnEffect = AstraFx.hitColor(b);
			}
		});
	}
	public void railgunShootFx() {
		railgunShootFx(1f);
	}

	public void railgunShootFx(float hitScale) {
		ammoTypes.forEach(e -> {
			if (e.value instanceof BasicBulletType b) {
				b.shootEffect = AstraFx.railgunShoot(b);
				b.hitColor = b.backColor;
				b.hitEffect = AstraFx.boltPierce(b, hitScale, 1, 9);
				b.despawnEffect = AstraFx.dynamicBurst(b, hitScale);
			}
		});
	}

	public class AstraItemTurretBuild extends ItemTurretBuild {
		public @Nullable float[] curHeats;

		@Override public void updateTile() {
			if (heats > 0) {
				if (curHeats == null) curHeats = new float[heats];
				for (int i = 0; i < heats; i++) {
					curHeats[i] = Mathf.approachDelta(curHeats[i], 0, 1 / cooldownTime);
				}
			}
			super.updateTile();
		}

		@Override protected void bullet(BulletType type, float xOffset, float yOffset, float angleOffset, Mover mover) {
			super.bullet(type, xOffset, yOffset, angleOffset, mover);

			if (heats > 0) {
                curHeats[barrelCounter % heats] = 1f;
            }
		}
	}
}