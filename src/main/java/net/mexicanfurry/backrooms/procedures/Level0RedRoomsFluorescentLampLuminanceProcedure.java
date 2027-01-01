package net.mexicanfurry.backrooms.procedures;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.BlockState;

public class Level0RedRoomsFluorescentLampLuminanceProcedure {
	public static double execute(BlockState blockstate) {
		double light_level = 0;
		if ((getPropertyByName(blockstate, "light_level") instanceof BooleanProperty _getbp2 && blockstate.getValue(_getbp2)) == true) {
			light_level = 10;
		} else {
			light_level = 0;
		}
		return light_level;
	}

	private static Property<?> getPropertyByName(BlockState state, String name) {
		for (Property<?> property : state.getProperties()) {
			if (property.getName().equals(name)) {
				return property;
			}
		}
		return null;
	}
}