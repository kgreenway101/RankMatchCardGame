import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HighScoreTableTest {

    @Test
    public void addResultAddsEntry(){
        HighScoreTable table = new HighScoreTable();
        int before = table.getEntries().size();
        GameResult result = new GameResult("Tester", 0, 2, 10);
        table.addResult(result);
        assertEquals(before + 1, table.getEntries().size());
    }

    @Test
    public void saveThenLoadKeepsScore(){
        HighScoreTable table = new HighScoreTable();
        table.addResult(new GameResult("SaveTest", 0, 2, 10));
        table.save();
        HighScoreTable reloaded = new HighScoreTable();
        boolean found = false;
        for (ScoreEntry entry : reloaded.getEntries()) {
            if (entry.getPlayerName().equals("SaveTest")) {
                found = true;

            }
        }
        assertTrue(found);


    }

}
