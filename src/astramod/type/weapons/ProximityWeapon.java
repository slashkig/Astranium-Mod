package astramod.type.weapons;

import arc.math.Mathf;
import mindustry.entities.units.*;
import mindustry.gen.*;

public class ProximityWeapon extends AstraWeapon {
	public ProximityWeapon(String name) {
		super(name);
	}

	public ProximityWeapon() {
		super();
	}

	@Override public boolean shouldShoot(Unit unit, WeaponMount mount, boolean wasFlipped, float velLen) {
		return super.shouldShoot(unit, mount, wasFlipped, velLen) && Mathf.within(unit.x, unit.y, mount.aimX, mount.aimY, range() + Mathf.len(x, y));
	}
}