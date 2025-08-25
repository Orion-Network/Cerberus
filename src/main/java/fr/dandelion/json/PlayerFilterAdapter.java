package fr.dandelion.json;

import com.google.gson.*;
import fr.dandelion.filter.BlacklistFilter;
import fr.dandelion.filter.PlayerFilter;
import fr.dandelion.filter.WhitelistFilter;

import java.lang.reflect.Type;

public class PlayerFilterAdapter implements JsonSerializer<PlayerFilter>, JsonDeserializer<PlayerFilter> {
    @Override
    public JsonElement serialize(PlayerFilter src, Type typeOfSrc, JsonSerializationContext context) {
        JsonObject obj = context.serialize(src).getAsJsonObject();
        if (src instanceof WhitelistFilter) {
            obj.addProperty("type", "whitelist");
        } else if (src instanceof BlacklistFilter) {
            obj.addProperty("type", "blacklist");
        }
        return obj;
    }

    @Override
    public PlayerFilter deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        JsonObject obj = json.getAsJsonObject();
        String type = obj.get("type").getAsString();
        return switch (type) {
            case "whitelist" -> context.deserialize(obj, WhitelistFilter.class);
            case "blacklist" -> context.deserialize(obj, BlacklistFilter.class);
            default -> throw new JsonParseException("Type unknown: " + type);
        };
    }
}