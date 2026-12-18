import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameResultTest {
    @Test
    public void scoreMatchesSpecExample() {
        GameResult result = new GameResult("Test", 0, 2, 16);
        for (int i = 1; i <= 7; i++) {
            result.addCard(new Card(0, 0));
        }
        assertEquals(4.5, result.calculateScore(), 0.001);

    }

    @Test
    public void perfectGuessScoresZero() {
        GameResult result = new GameResult("Test",
                0, 2, 10);
        for (int i = 0; i < 10; i++) {
            result.addCard(new Card(0, 0));
        }
        assertEquals(0.0, result.calculateScore(), 0.001);
    }
}
