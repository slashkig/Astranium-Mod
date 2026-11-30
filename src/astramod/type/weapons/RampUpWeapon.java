package astramod.type.weapons;

import arc.scene.ui.layout.Table;
import arc.util.*;
import mindustry.entities.units.*;
import mindustry.gen.*;
import mindustry.type.*;
import mindustry.world.meta.*;
import astramod.world.meta.*;

public class RampUpWeapon extends AstraWeapon {
	/** Maximum fraction of reload time that can be reduced by ramp-up. */
	public float rampupFactor = 0f;
	/** Maximum fraction of speed that is reduced by ramp-up. */
	public float slowdownFactor = -1f;

	public RampUpWeapon(String name) {
		super(name);
		linearWarmup = true;
		continuous = false;
	}

	@Override public void init() {
		super.init();
		if (slowdownFactor == -1f) slowdownFactor = rampupFactor;
	}

	@Override public void statReload(UnitType u, Table t) {
		AstraStatValues.addRowString(t, "[lightgray]@: @[white]@ - @ @",
			Stat.reload.localized(),
			mirror ? "2x " : "",
			Strings.autoFixed(shoot.shots * 60f / reload, 2),
			Strings.autoFixed(shoot.shots * 60f / (reload * (1f - rampupFactor)), 2),
			StatUnit.perSecond.localized()
		);
		AstraStatValues.addRowString(t, "[lightgray]@: [white]@ @",
			AstraStat.rampupTime.localized(),
			Strings.autoFixed(1f / (Time.toSeconds * shootWarmupSpeed), 2),
			StatUnit.seconds.localized()
		);
	}

	@Override protected void updateReload(Unit unit, WeaponMount mount) {
		super.updateReload(unit, mount);
		unit.applyDynamicStatus().speedMultiplier = 1f - (slowdownFactor * mount.warmup);
	}

	@Override public float newReload(Unit unit, WeaponMount mount) {
		return Math.max(mount.reload - Time.delta * unit.reloadMultiplier / (1f - rampupFactor * mount.warmup), 0f);
	}

	@Override public float shotsPerSec() {
		return super.shotsPerSec() / (1f - rampupFactor * 0.5f);
	}
}