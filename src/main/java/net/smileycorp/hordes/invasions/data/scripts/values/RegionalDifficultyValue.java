package net.smileycorp.hordes.invasions.data.scripts.values;

import com.electronwill.nightconfig.core.io.ParsingException;
import com.google.gson.JsonObject;
import net.smileycorp.atlas.api.data.DataType;
import net.smileycorp.hordes.invasions.data.HordesLogger;
import net.smileycorp.hordes.invasions.data.scripts.HordeContext;
import net.smileycorp.hordes.invasions.event.HordePlayerEvent;

public class RegionalDifficultyValue <T extends Number & Comparable<T>> implements Value<T> {

	private final DataType<T> type;

	public RegionalDifficultyValue(DataType<T> type) {
		this.type = type;
	}

	@Override
	public T get(HordeContext<? extends HordePlayerEvent> ctx) {
		return type.cast(ctx.getWorld().getCurrentDifficultyAt(ctx.getEntity().blockPosition()).getEffectiveDifficulty());
	}

	public static <T extends Comparable<T>> Value<T> deserialize(JsonObject obj, DataType<T> type) {
		if (type == DataType.FLOAT || type == DataType.DOUBLE) return new RegionalDifficultyValue(type);
		HordesLogger.logError("incorrect data type for value hordes:regional_difficulty", new ParsingException("data type must be float or double"));
		return null;
	}

}
