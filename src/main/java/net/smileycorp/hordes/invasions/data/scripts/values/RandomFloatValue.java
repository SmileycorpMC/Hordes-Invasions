package net.smileycorp.hordes.invasions.data.scripts.values;

import com.electronwill.nightconfig.core.io.ParsingException;
import com.google.gson.JsonObject;
import net.smileycorp.atlas.api.data.DataType;
import net.smileycorp.hordes.invasions.data.HordesLogger;
import net.smileycorp.hordes.invasions.data.scripts.HordeContext;
import net.smileycorp.hordes.invasions.event.HordePlayerEvent;

public class RandomFloatValue<T extends Number & Comparable<T>> implements Value<T> {

	private final DataType<T> type;

	protected RandomFloatValue(DataType<T> type) {
		this.type = type;
	}

	@Override
	public T get(HordeContext<? extends HordePlayerEvent> ctx) {
		return type.cast(ctx.getRandom().nextFloat());
	}

	public static <T extends Comparable<T>> Value<T> deserialize(JsonObject obj, DataType<T> type) {
		if (type == DataType.FLOAT || type == DataType.DOUBLE) return new RandomFloatValue(type);
		HordesLogger.logError("incorrect data type for value hordes:random_float", new ParsingException("data type must be float or double"));
		return null;
	}

}
