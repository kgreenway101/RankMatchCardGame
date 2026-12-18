import java.util.ArrayList;

public class GameResult{

    private String playerName;
    private int targetRank;
    private int matchesRequired;
    private int guess;
    private final ArrayList<Card> listOfCardsDealt = new ArrayList<Card>();

    public GameResult(String playerName, int targetRank, int matchesRequired, int guess) {
        this.playerName = playerName;
        this.targetRank = targetRank;
        this.matchesRequired = matchesRequired;
        this.guess = guess;
    }

    public int getTargetRank() {
        return targetRank;
    }

    public int getMatchesRequired() {
        return matchesRequired;
    }

    public int getNumberDealt() {
        return listOfCardsDealt.size();
    }

    public ArrayList<Card> getListOfCardsDealt() {
        return listOfCardsDealt;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getGuess() {
        return guess;
    }



    public void addCard(Card card) {
        listOfCardsDealt.add(card);
    }

    public double calculateScore() {
        return Math.abs(getNumberDealt() - guess) / (double) matchesRequired;
    }


}