package astramod.type.weapons;

import arc.math.*;
import arc.math.geom.*;
import arc.scene.ui.layout.Table;
import arc.struct.*;
import arc.util.*;
import mindustry.Vars;
import mindustry.audio.SoundLoop;
import mindustry.entities.*;
import mindustry.entities.units.WeaponMount;
import mindustry.gen.*;
import mindustry.type.*;
import mindustry.world.meta.*;
import astramod.world.meta.*;

import static mindustry.Vars.*;

public class AstraWeapon extends Weapon {
	public boolean extendedStats = true;

	public AstraWeapon(String name) {
		super(name);
	}

	public AstraWeapon() {
		super();
	}

	@Override public void addStats(UnitType u, Table t) {
		if (inaccuracy > 0f) {
			AstraStatValues.addRowString(t, "[lightgray]@: [white]@ @", Stat.inaccuracy.localized(), (int)inaccuracy, StatUnit.degrees.localized());
		}
		if (!alwaysContinuous && reload > 0 && !bullet.killShooter) {
			statReload(u, t);
		}
		extraWeaponStats(u, t);

		if (extendedStats) AstraStatValues.astraAmmo(ObjectMap.of(u, bullet)).display(t);
		else StatValues.ammo(ObjectMap.of(u, bullet)).display(t);
	}

	@Override public float dps() {
		return bullet.estimateDPS() * shotsPerSec();
	}

	@Override public float shotsPerSec() {
		return shoot.shots * bullet.createChance * 60f / reload;
	}

	public void statReload(UnitType u, Table t) {
		AstraStatValues.addRowString(t, "[lightgray]@: @[white]@ @",
			Stat.reload.localized(),
			mirror ? "2x " : "",
			Strings.autoFixed(shotsPerSec(), 2),
			StatUnit.perSecond.localized()
		);
	}

	public void extraWeaponStats(UnitType u, Table t) {
		if (minShootVelocity >= 0f) {
			AstraStatValues.addRow(t, "bullet.minshootvel", minShootVelocity * Time.toSeconds / tilesize);
		}
		if (maxShootVelocity >= 0f) {
			AstraStatValues.addRow(t, "bullet.maxshootvel", minShootVelocity * Time.toSeconds / tilesize);
		}
	}

	@Override public void update(Unit unit, WeaponMount mount) {
		boolean canShoot = unit.canShoot();

		float lastReload = mount.reload;
		updateReload(unit, mount);

		float warmupTarget = (canShoot && mount.shoot) || (continuous && mount.bullet != null) || mount.charging ? 1f : 0f;
		mount.warmup = linearWarmup ? Mathf.approachDelta(mount.warmup, warmupTarget, shootWarmupSpeed) :
			Mathf.lerpDelta(mount.warmup, warmupTarget, shootWarmupSpeed);

		float
			mountX = unit.x + Angles.trnsx(unit.rotation - 90, x, y),
			mountY = unit.y + Angles.trnsy(unit.rotation - 90, x, y);

		// Find a new target if applicable
		if (!controllable && autoTarget) {
			updateAutoTarget(unit, mount, mountX, mountY, canShoot);
		}

		// Rotate if applicable
		updateRotation(unit, mount, mountX, mountY, (mount.rotate || mount.shoot) && canShoot);

		float
			weaponRotation = unit.rotation - 90 + (rotate ? mount.rotation : baseRotation),
			bulletX = mountX + Angles.trnsx(weaponRotation, this.shootX, this.shootY),
			bulletY = mountY + Angles.trnsy(weaponRotation, this.shootX, this.shootY),
			shootAngle = bulletRotation(unit, mount, bulletX, bulletY);

		if (alwaysShooting) mount.shoot = true;

		// Update continuous state
		if (continuous && mount.bullet != null) {
			updateContinuous(unit, mount, bulletX, bulletY, weaponRotation, shootAngle);
		} else {
			// Heat decreases when not firing
			mount.heat = Math.max(mount.heat - Time.delta * unit.reloadMultiplier / cooldownTime, 0);

			if (mount.sound != null) {
				mount.sound.update(bulletX, bulletY, false);
			}
		}

		// Flip weapon shoot side for alternating weapons
		boolean wasFlipped = mount.side;
		if (otherSide >= 0 && alternate && mount.side == flipSprite && otherSide < unit.mounts.length && mount.reload <= reload / 2f && lastReload > reload / 2f) {
			unit.mounts[otherSide].side = !unit.mounts[otherSide].side;
			mount.side = !mount.side;
		}

		if (!headless && activeSound != Sounds.none && mount.shoot && canShoot && mount.warmup >= minWarmup) {
			Vars.control.sound.loop(activeSound, unit, activeSoundVolume);
		}

		// Shoot if applicable
		if (canShoot && shouldShoot(unit, mount, wasFlipped, unit.isRemote() ? unit.vel.len() : unit.deltaLen() / Time.delta)) {
			shoot(unit, mount, bulletX, bulletY, shootAngle);
			resetReload(mount);
		}
	}

	public boolean shouldShoot(Unit unit, WeaponMount mount, boolean wasFlipped, float velLen) {
		return mount.shoot // Must be shooting
			&& !(bullet.killShooter && mount.totalShots > 0) // If the bullet kills the shooter, you should only ever be able to shoot once
			&& (!alternate || wasFlipped == flipSprite)
			&& mount.warmup >= minWarmup // Must be warmed up
			&& velLen >= minShootVelocity && (maxShootVelocity == -1 || velLen <= maxShootVelocity) // Check velocity requirements
			&& (mount.reload <= 0.0001f || (alwaysContinuous && mount.bullet == null)) // Reload has to be 0, or it has to be an always-continuous weapon
			&& (alwaysShooting || Angles.within(rotate ? mount.rotation : unit.rotation + baseRotation, mount.targetRotation, shootCone)); // Has to be within the cone
	}

	protected void updateReload(Unit unit, WeaponMount mount) {
		mount.reload = newReload(unit, mount);
		mount.recoil = Mathf.approachDelta(mount.recoil, 0f, unit.reloadMultiplier / recoilTime);
		if (recoils > 0) {
			if (mount.recoils == null) mount.recoils = new float[recoils];
			for (int i = 0; i < recoils; i++) {
				mount.recoils[i] = Mathf.approachDelta(mount.recoils[i], 0f, unit.reloadMultiplier / recoilTime);
			}
		}
		mount.smoothReload = Mathf.lerpDelta(mount.smoothReload, mount.reload / reload, smoothReloadSpeed);
		mount.charge = mount.charging && shoot.firstShotDelay > 0f ? Mathf.approachDelta(mount.charge, 1f, 1f / shoot.firstShotDelay) : 0f;
	}

	public float newReload(Unit unit, WeaponMount mount) {
		return Math.max(mount.reload - Time.delta * unit.reloadMultiplier, 0f);
	}

	protected void resetReload(WeaponMount mount) {
		mount.reload = reload;
	}

	protected void updateAutoTarget(Unit unit, WeaponMount mount, float mountX, float mountY, boolean canShoot) {
		if ((mount.retarget -= Time.delta) <= 0f) {
			mount.target = findTarget(unit, mountX, mountY, bullet.range, bullet.collidesAir, bullet.collidesGround);
			mount.retarget = mount.target == null ? targetInterval : targetSwitchInterval;
		}

		if (mount.target != null && checkTarget(unit, mount.target, mountX, mountY, bullet.range)) {
			mount.target = null;
		}

		boolean shoot = false;

		if (mount.target != null) {
			shoot = mount.target.within(mountX, mountY, bullet.range + Math.abs(shootY) + (mount.target instanceof Sized s ? s.hitSize() / 2f : 0f)) && canShoot;

			if (predictTarget) {
				Vec2 to = Predict.intercept(unit, mount.target, bullet);
				mount.aimX = to.x;
				mount.aimY = to.y;
			} else {
				mount.aimX = mount.target.x();
				mount.aimY = mount.target.y();
			}
		}

		mount.shoot = mount.rotate = shoot;

		// Note that shooting state is not affected, as these cannot be controlled
		// Logic will return shooting as false even if these return true, which is fine
	}

	protected void updateRotation(Unit unit, WeaponMount mount, float mountX, float mountY, boolean shouldRotate) {
		if (rotate && shouldRotate) {
			mount.targetRotation = Angles.angle(mountX, mountY, mount.aimX, mount.aimY) - unit.rotation;
			mount.rotation = Angles.moveToward(mount.rotation, mount.targetRotation, rotateSpeed * Time.delta);
			if (rotationLimit < 360f) {
				float dst = Angles.angleDist(mount.rotation, baseRotation);
				if (dst > rotationLimit / 2f) {
					mount.rotation = Angles.moveToward(mount.rotation, baseRotation, dst - rotationLimit / 2f);
				}
			}
		} else if (!rotate) {
			mount.rotation = baseRotation;
			mount.targetRotation = unit.angleTo(mount.aimX, mount.aimY);
		}
	}

	protected void updateContinuous(Unit unit, WeaponMount mount, float bulletX, float bulletY, float weaponRotation, float shootAngle) {
		if (!mount.bullet.isAdded() || mount.bullet.time >= mount.bullet.lifetime || mount.bullet.type != bullet) {
			mount.bullet = null;
		} else {
			mount.bullet.rotation(weaponRotation + 90);
			mount.bullet.set(bulletX, bulletY);
			mount.reload = reload;
			mount.recoil = 1f;
			unit.vel.add(Tmp.v1.trns(mount.bullet.rotation() + 180f, mount.bullet.type.recoil * Time.delta));
			if (shootSound != Sounds.none && !headless) {
				if (mount.sound == null) mount.sound = new SoundLoop(shootSound, 1f);
				mount.sound.update(bulletX, bulletY, true);
			}

			// Target length of laser
			float shootLength = Math.min(Mathf.dst(bulletX, bulletY, mount.aimX, mount.aimY), range());
			// Current length of laser
			float curLength = Mathf.dst(bulletX, bulletY, mount.bullet.aimX, mount.bullet.aimY);
			// Resulting length of the bullet (smoothed)
			float resultLength = Mathf.approachDelta(curLength, shootLength, aimChangeSpeed);
			// Actual aim end point based on length
			Tmp.v1.trns(shootAngle, mount.lastLength = resultLength).add(bulletX, bulletY);

			mount.bullet.aimX = Tmp.v1.x;
			mount.bullet.aimY = Tmp.v1.y;

			if (alwaysContinuous && mount.shoot) {
				mount.bullet.time = mount.bullet.lifetime * mount.bullet.type.optimalLifeFract * mount.warmup;
				mount.bullet.keepAlive = true;

				unit.apply(shootStatus, shootStatusDuration);
			}
		}
	}
}