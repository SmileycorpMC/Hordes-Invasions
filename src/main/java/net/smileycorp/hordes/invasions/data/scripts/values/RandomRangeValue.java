package net.smileycorp.hordes.invasions.data.scripts.values;

import com.electronwill.nightconfig.core.io.ParsingException;
import com.google.gson.JsonObject;
import net.smileycorp.atlas.api.data.DataType;
import net.smileycorp.hordes.invasions.data.HordesLogger;
import net.smileycorp.hordes.invasions.data.scripts.DataRegistry;
import net.smileycorp.hordes.invasions.data.scripts.HordeContext;
import net.smileycorp.hordes.invasions.event.HordePlayerEvent;

public class RandomRangeValue<T extends Number & Comparable<T>> implements Value<T> {

	private final DataType<T> type;
	private final Value<Integer> min, max;

	protected RandomRangeValue(DataType<T> type, Value<Integer> min, Value<Integer> max) {
		this.type = type;
		this.min = min;
		this.max = max;
	}

	@Override
	public T get(HordeContext<? extends HordePlayerEvent> ctx) {
		int min = this.min.get(ctx);
		int difference = this.max.get(ctx) - min;
		return type.cast(difference <= 0 ? min : min + ctx.getRandom().nextInt(difference));
	}

	public static <T extends Comparable<T>> Value<T> deserialize(JsonObject obj, DataType<T> type) {
		if (type.isNumber()) {
			try {
				Value<Integer> min = DataRegistry.readValue(DataType.INT, obj.get("min"));
				Value<Integer> max = DataRegistry.readValue(DataType.INT, obj.get("max"));
				return new RandomRangeValue(type, min, max);
			} catch (Exception e) {
				HordesLogger.logError("incorrect data type for value hordes:random_range", e);
			}
		} else HordesLogger.logError("incorrect data type for value hordes:random_range", new ParsingException("data type must be a number"));
		return null;
	}

}
