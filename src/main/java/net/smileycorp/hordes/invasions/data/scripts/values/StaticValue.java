package net.smileycorp.hordes.invasions.data.scripts.values;

import com.google.gson.JsonObject;
import net.smileycorp.atlas.api.data.DataType;
import net.smileycorp.hordes.invasions.data.scripts.HordeContext;
import net.smileycorp.hordes.invasions.event.HordePlayerEvent;

public class StaticValue<T extends Comparable<T>> implements Value<T> {

    private final T value;

    public StaticValue(T value) {
        this.value = value;
    }

    @Override
    public T get(HordeContext<? extends HordePlayerEvent> ctx) {
        return value;
    }

    public static <T extends Comparable<T>> StaticValue<T> deserialize(JsonObject json, DataType<T> type) {
        return new StaticValue<>(type.readFromJson(json.get("value")));
    }

}
