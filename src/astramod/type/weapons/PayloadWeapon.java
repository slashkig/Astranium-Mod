package astramod.type.weapons;

import mindustry.entities.*;
import mindustry.entities.bullet.*;
import mindustry.gen.*;
import mindustry.type.Weapon;

public class PayloadWeapon extends Weapon {
	public PayloadWeapon(float damage, float radius, Effect effect) {
		super();

		reload = 1f;
		shootCone = 360f;
		mirror = false;
		shootOnDeath = true;

		shootOnDeathEffect = effect;
		shootSound = Sounds.none;

		bullet = new ExplosionBulletType(damage, radius) {{
			collidesAir = false;
			shootEffect = effect;
		}};
	}
}