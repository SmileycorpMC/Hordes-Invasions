package net.smileycorp.hordes.invasions.data.scripts.functions;

import com.google.gson.JsonElement;
import net.smileycorp.hordes.invasions.data.scripts.HordeContext;
import net.smileycorp.hordes.invasions.data.scripts.conditions.Condition;
import net.smileycorp.hordes.invasions.event.HordePlayerEvent;

import java.util.List;

public interface HordeFunction<T extends HordePlayerEvent> {

	void apply(HordeContext<T> ctx);

	interface Deserializer<T extends HordePlayerEvent> {

		HordeFunction<T> apply(JsonElement element);

	}

}