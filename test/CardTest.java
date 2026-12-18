import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class CardTest {
    @Test
    public void toStringShhowsRankAndresult() {
        Card card = new Card(11, 3);
        assertEquals("King of Spades", card.toString());
    }

    @Test
    public void getRankIndexReturnsStoredRank(){
        Card card = new Card(11, 3);
        assertEquals(11, card.getRankIndex());
    }



}
