import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class ScoreEntryTest {

    @Test
    public void lowerScoreComesFirst() {
        ScoreEntry low = new ScoreEntry(2, "A", 1.5);
        ScoreEntry high = new ScoreEntry(2, "B", 4.0);
        assertTrue(low.compareTo(high) < 0);
    }
}
