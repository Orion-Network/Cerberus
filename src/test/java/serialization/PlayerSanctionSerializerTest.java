package serialization;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.dandelion.json.SanctionAdapter;
import fr.dandelion.player.SanctionPlayer;
import fr.dandelion.sanctions.Sanction;
import fr.dandelion.sanctions.ban.PermanentBan;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerSanctionSerializerTest {
    Gson gson = new GsonBuilder().registerTypeAdapter(Sanction.class, new SanctionAdapter()).create();

    @Test
    public void testPlayerSanctionSerialization() {
        SanctionPlayer playerSanction = new SanctionPlayer();
        playerSanction.addSanction(new PermanentBan("Violation of rules"));

        String json = gson.toJson(playerSanction);
        SanctionPlayer deserializedPlayerSanction = gson.fromJson(json, SanctionPlayer.class);
        String reJson = gson.toJson(deserializedPlayerSanction);
        assertEquals(json, reJson);
    }
}
