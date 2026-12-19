package net.smileycorp.hordes.invasions.data.scripts.values;

import com.google.gson.JsonObject;
import net.smileycorp.atlas.api.data.DataType;
import net.smileycorp.hordes.invasions.data.HordesLogger;
import net.smileycorp.hordes.invasions.data.scripts.DataRegistry;
import net.smileycorp.hordes.invasions.data.scripts.HordeContext;
import net.smileycorp.hordes.invasions.event.HordePlayerEvent;

public class CastValue<T extends Comparable<T>, V extends Comparable<V>> implements Value<T> {

    private final DataType<T> type;
    private final Value<V> value;

    public CastValue(DataType<T> type, Value<V> value) {
        this.type = type;
        this.value = value;
    }

    @Override
    public T get(HordeContext<? extends HordePlayerEvent> ctx) {
        return type.cast(value.get(ctx));
    }
    
    public static <T extends Comparable<T>, V extends Comparable<V>> CastValue<T, V> deserialize(JsonObject obj, DataType<T> type) {
        try {
            DataType<V> castedType = DataType.of(obj.get("type").getAsString());
            Value<V> value = DataRegistry.readValue(castedType, obj.get("value"));
            return new CastValue<>(type, value);
        } catch(Exception e) {
            HordesLogger.logError("Incorrect parameters for value hordes:cast", e);
        }
        return null;
    }
    
}
