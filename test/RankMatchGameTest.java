import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;


public class RankMatchGameTest {

    @Test
    public void lastCardMatchesTarget() {
        RankMatchGame game = new RankMatchGame();
        GameResult result = game.playGame("Test", 11, 2, 20);
        ArrayList<Card> cards = result.getListOfCardsDealt();
        Card last = cards.get(cards.size() - 1);
        assertEquals(11, last.getRankIndex());

    }

    @Test
    public void computerGuessForThreeMatches(){
        RankMatchGame game = new RankMatchGame();
        assertEquals(32, game.computerGuess(3));

    }


}
