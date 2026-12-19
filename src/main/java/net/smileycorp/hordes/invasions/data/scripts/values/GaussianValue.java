package net.smileycorp.hordes.invasions.data.scripts.values;

import com.electronwill.nightconfig.core.io.ParsingException;
import com.google.gson.JsonObject;
import net.smileycorp.atlas.api.data.DataType;
import net.smileycorp.hordes.invasions.data.HordesLogger;
import net.smileycorp.hordes.invasions.data.scripts.HordeContext;
import net.smileycorp.hordes.invasions.event.HordePlayerEvent;

public class GaussianValue implements Value<Double> {

	@Override
	public Double get(HordeContext<? extends HordePlayerEvent> ctx) {
		return ctx.getRandom().nextGaussian();
	}

	public static <T extends Comparable<T>> Value<T> deserialize(JsonObject obj, DataType<T> type) {
		if (type == DataType.DOUBLE) return (Value<T>) new GaussianValue();
		HordesLogger.logError("incorrect data type for value hordes:gaussian", new ParsingException("data type must be double"));
		return null;
	}

}
