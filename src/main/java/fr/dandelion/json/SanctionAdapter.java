package fr.dandelion.json;

import com.google.gson.*;
import fr.dandelion.sanctions.Sanction;
import fr.dandelion.sanctions.Timed;

import java.lang.reflect.Type;

public class SanctionAdapter implements JsonSerializer<Sanction>, JsonDeserializer<Sanction> {

    @Override
    public Sanction deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        Sanction.SanctionType sanctionType = Sanction.SanctionType.valueOf(jsonObject.get("type").getAsString());
        String reason = jsonObject.get("reason").getAsString();

        if(jsonObject.has("time")) {
            long time = jsonObject.get("time").getAsLong();
            switch (sanctionType) {
                case BAN -> {
                    return new fr.dandelion.sanctions.ban.TimedBan(reason, time);
                }
                case MUTE -> {
                    return new fr.dandelion.sanctions.mute.TimedMute(reason, time);
                }
                default -> throw new JsonParseException("Unknown sanction type: " + sanctionType);
            }
        } else {
            switch (sanctionType) {
                case BAN -> {
                    return new fr.dandelion.sanctions.ban.PermanentBan(reason);
                }
                case MUTE -> {
                    return new fr.dandelion.sanctions.mute.PermanentMute(reason);
                }
                default -> throw new JsonParseException("Unknown sanction type: " + sanctionType);
            }
        }
    }

    @Override
    public JsonElement serialize(Sanction sanction, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", sanction.getSanctionType().name());
        jsonObject.addProperty("reason", sanction.reason());
        if(sanction instanceof Timed timedSanction) {
            jsonObject.addProperty("time", timedSanction.getRemainingTimeMillis());
        }
        return jsonObject;
    }
}
