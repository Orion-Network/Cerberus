package serialization;

import fr.dandelion.filter.BlacklistFilter;
import fr.dandelion.filter.PlayerFilter;
import fr.dandelion.filter.PlayerFilterLoader;
import fr.dandelion.filter.WhitelistFilter;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerFilterLoaderTest {
    @Test
    public void testSerialization() {
        PlayerFilter filter = new BlacklistFilter(Set.of("Player1", "Player2", "Player3"));
        String serialized = PlayerFilterLoader.save(filter);

        PlayerFilter deserialized = PlayerFilterLoader.load(serialized);
        String reSerialized = PlayerFilterLoader.save(deserialized);
        System.out.println(serialized);
        assertEquals(serialized, reSerialized);
    }
}
