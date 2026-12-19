package net.smileycorp.hordes.invasions.data.scripts.values;

import com.google.common.collect.Lists;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.datafixers.util.Pair;
import net.smileycorp.atlas.api.data.DataType;
import net.smileycorp.hordes.invasions.data.HordesLogger;
import net.smileycorp.hordes.invasions.data.HordesParsingException;
import net.smileycorp.hordes.invasions.data.scripts.DataRegistry;
import net.smileycorp.hordes.invasions.data.scripts.HordeContext;
import net.smileycorp.hordes.invasions.data.scripts.conditions.Condition;
import net.smileycorp.hordes.invasions.event.HordePlayerEvent;

import java.util.List;

public class CaseValue<T extends Comparable<T>> implements Value<T> {

    private final Value<T> defaultValue;
    private final List<Pair<Value<T>, List<Condition>>> values;

    public CaseValue(Value<T> defaultValue, List<Pair<Value<T>, List<Condition>>> values) {
        this.defaultValue = defaultValue;
        this.values = values;
    }

    @Override
    public T get(HordeContext<? extends HordePlayerEvent> ctx) {
        for (Pair<Value<T>, List<Condition>> pair : values) if (DataRegistry.canApply(pair.getSecond(), ctx)) return pair.getFirst().get(ctx);
        return defaultValue.get(ctx);
    }
    
    public static <T extends Comparable<T>> CaseValue<T> deserialize(JsonObject obj, DataType<T> type) {
        try {
            Value<T> defaultValue = DataRegistry.readValue(type, obj.get("default"));
            if (defaultValue == null) throw new NullPointerException("Must have a valid default value.");
            List<Pair<Value<T>, List<Condition>>> values = Lists.newArrayList();
            for (JsonElement element : obj.get("value").getAsJsonArray()) {
                if (!element.isJsonObject()) throw new HordesParsingException("Value " + element + " must be a json object");
                JsonObject json = element.getAsJsonObject();
                Value<T> value = DataRegistry.readValue(type, json.get("value"));
                List<Condition> conditions = Lists.newArrayList();
                if (json.has("conditions")) json.get("conditions").getAsJsonArray().forEach(condition ->
                        conditions.add(DataRegistry.readCondition(condition.getAsJsonObject())));
                values.add(Pair.of(value, conditions));
            }
            return new CaseValue<>(defaultValue, values);
        } catch(Exception e) {
            HordesLogger.logError("Incorrect parameters for value hordes:case", e);
        }
        return null;
    }
    
}
