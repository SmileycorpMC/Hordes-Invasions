package net.smileycorp.hordes.invasions.data.scripts.functions;

import com.google.gson.JsonElement;
import net.smileycorp.hordes.invasions.event.HordePlayerEvent;

public interface NestedHordeFunction<T extends HordePlayerEvent> extends HordeFunction<T> {

    Class<T> getEventClass();

    interface Deserializer<T extends HordePlayerEvent> extends HordeFunction.Deserializer<T> {

        NestedHordeFunction<T> apply(JsonElement element);

    }

}
