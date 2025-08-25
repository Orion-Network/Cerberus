package serialization;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.dandelion.json.SanctionAdapter;
import fr.dandelion.sanctions.Sanction;
import fr.dandelion.sanctions.ban.PermanentBan;
import fr.dandelion.sanctions.ban.TimedBan;
import fr.dandelion.sanctions.mute.PermanentMute;
import fr.dandelion.sanctions.mute.TimedMute;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SanctionSerializerTest {
    Gson gson = new GsonBuilder().registerTypeAdapter(Sanction.class, new SanctionAdapter()).create();

    @Test
    public void testBanSerialization() {
        PermanentBan permanentBan = new PermanentBan("Violation of rules");
        String json = gson.toJson(permanentBan, Sanction.class);
        Sanction deserializedBan = gson.fromJson(json, Sanction.class);
        String reJson = gson.toJson(deserializedBan, Sanction.class);
        assertEquals(json, reJson);
    }

    @Test
    public void testMuteSerialization() {
        PermanentMute permanentMute = new PermanentMute("Spamming chat");
        String json = gson.toJson(permanentMute, Sanction.class);
        Sanction deserializedMute = gson.fromJson(json, Sanction.class);
        String reJson = gson.toJson(deserializedMute, Sanction.class);
        assertEquals(json, reJson);
    }

    @Test
    public void testTimedBanSerialization() {
        TimedBan timedBan = new TimedBan("Temporary ban", 3600000); // 1 hour
        String json = gson.toJson(timedBan, Sanction.class);
        Sanction deserializedTimedBan = gson.fromJson(json, Sanction.class);
        String reJson = gson.toJson(deserializedTimedBan, Sanction.class);
        assertEquals(json, reJson);
    }

    @Test
    public void testTimedMuteSerialization() {
        TimedMute timedMute = new TimedMute("Temporary mute", 1800000); // 30 minutes
        String json = gson.toJson(timedMute, Sanction.class);
        Sanction deserializedTimedMute = gson.fromJson(json, Sanction.class);
        String reJson = gson.toJson(deserializedTimedMute, Sanction.class);
        assertEquals(json, reJson);
    }
}
