package astramod.ai.types;

import arc.math.geom.*;
import arc.util.*;
import mindustry.gen.*;
import astramod.AstraVars;
import astramod.math.MathUtil;

public interface FormationAI {
	Unit unit();

	@Nullable public Unit getLeft();

	@Nullable public Unit getRight();

	public void setLeft(@Nullable Unit unit);

	public void setRight(@Nullable Unit unit);

	public default boolean hasLeft() {
		return getLeft() != null;
	}

	public default boolean hasRight() {
		return getRight() != null;
	}

	public default boolean isEscortable(Unit unit) {
		return getLeft() == unit || getRight() == unit || !hasLeft() || !hasRight();
	}

	public default Vec2 escortPos(Hitboxc escort) {
		return escortPos(escort, getSide(escort));
	}

	public default Vec2 escortPos(Hitboxc escort, int side) {
		return Tmp.v3.trns(
			unit().rotation + 135f * side,
			AstraVars.aiFormationSpacing + unit().hitSize + escort.hitSize()
		).add(unit().x, unit().y);
	}

	public default int getSide(Hitboxc escort) {
		int sign = MathUtil.angleBearing(unit().rotation, unit().angleTo(escort));
		if (sign == -1 && hasLeft() && getLeft() != escort) {
			return 1;
		} else if (sign == 1 && hasRight() && getRight() != escort) {
			return -1;
		} else return sign;
	}
}