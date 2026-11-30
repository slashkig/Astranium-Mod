package astramod.type.weapons;

import arc.scene.ui.layout.Table;
import arc.struct.*;
import arc.util.Strings;
import mindustry.entities.pattern.*;
import mindustry.entities.units.*;
import mindustry.gen.*;
import mindustry.type.*;
import mindustry.world.meta.*;
import astramod.world.meta.*;

public class SalvoWeapon extends AstraWeapon {
	public float salvoReload = 1f;
	public int salvoCount;
	public Seq<ShootPattern> shoots;
	public boolean customShootPattern;

	protected int totalShots;

	public SalvoWeapon(String name, int salvos, boolean createCustomShoots) {
		super(name);
		salvoCount = salvos;
		customShootPattern = createCustomShoots;
		mountType = SalvoMount::new;

		if (createCustomShoots) {
			shoots = new Seq<>(salvoCount);
			for (int i = 0; i < salvoCount; i++) {
				shoots.add(shoot);
			}
		}
	}

	public SalvoWeapon(int salvos, boolean createCustomShoots) {
		this("", salvos, createCustomShoots);
	}

	public SalvoWeapon(int salvos) {
		this(salvos, false);
	}

	@Override public void init() {
		super.init();

		totalShots = customShootPattern ? shoots.sum(p -> p.shots) : salvoCount;
		if (mirror) salvoReload *= 2f;
	}

	@Override public float shotsPerSec() {
		return totalShots * bullet.createChance * 60f / (reload + salvoReload * (salvoCount - 1));
	}

	@Override public void statReload(UnitType u, Table t) {
		AstraStatValues.addRowString(t, "[lightgray]@: @[white]@ @ ~ @ @",
			Stat.reload.localized(),
			mirror ? "2x " : "",
			totalShots, StatUnit.shots.localized().toLowerCase(),
			Strings.autoFixed(totalShots * bullet.createChance * 60f / (salvoReload * salvoCount), 2), StatUnit.perSecond.localized()
		);
		AstraStatValues.addRowString(t, "[lightgray]@: [white]@ @",
			AstraStat.reloadTime.localized(),
			Strings.autoFixed(reload / 60f, 2),
			StatUnit.seconds.localized()
		);
	}

	@Override public void update(Unit unit, WeaponMount mount) {
		if (customShootPattern) shoot = shoots.get(currentSalvo(mount));

		super.update(unit, mount);
	}

	@Override protected void shoot(Unit unit, WeaponMount mount, float shootX, float shootY, float rotation) {
		super.shoot(unit, mount, shootX, shootY, rotation);

		((SalvoMount)mount).salvoFired(salvoCount);
	}

	@Override protected void resetReload(WeaponMount mount) {
		mount.reload = currentSalvo(mount) == 0 ? reload : salvoReload;
	}

	@Override public void flip() {
		if (customShootPattern) {
			x *= -1;
			shootX *= -1;
			baseRotation *= -1f;
			flipSprite = !flipSprite;

			ObjectMap<ShootPattern, ShootPattern> mapped = new ObjectMap<>(salvoCount);
			shoots = shoots.map(shoot -> mapped.get(shoot, () -> {
				ShootPattern newShoot = shoot.copy();
				newShoot.flip();
				return newShoot;
			}));
		} else {
			super.flip();
		}
	}

	public static int currentSalvo(WeaponMount mount) {
		return mount instanceof SalvoMount m ? m.salvo : 0;
	}

	public static class SalvoMount extends WeaponMount {
		public int salvo;

		public SalvoMount(Weapon weapon) {
			super(weapon);
		}

		public void salvoFired(int salvoCount) {
			salvo = (salvo + 1) % salvoCount;
		}
	}
}