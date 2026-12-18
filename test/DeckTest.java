import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class DeckTest {
    @Test
    public void testDeckCreation() {
        Deck deck = new Deck();
        for (int i = 1; i <= 52; i++) {
            assertNotNull(deck.deal());
        }
    }

}
