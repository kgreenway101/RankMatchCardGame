import java.util.ArrayList;

public class RankMatch {

    public static void main(String[] args) {
        RankMatchGame game = new RankMatchGame();
        System.out.println("****************************");
        System.out.println("*** Welcome To RankMatch ***");
        System.out.println("****************************\n");

        int numPlayers = InputHelper.readIntInRange("Enter the number of players (1-4): \n", 1, 4);
        ArrayList<GameResult> results = new ArrayList<>();
        for (int i = 1; i <= numPlayers; i++) {
            results.add(game.playOneGame(i));
        }

        GameResult winner = findWinner(results);
        System.out.println("The winner is: " + winner.getPlayerName() + " with a score of " + String.format("%.1f", winner.calculateScore()));

        HighScoreTable table = new HighScoreTable();
        for (GameResult result : results) {
            table.addResult(result);
        }
        table.save();
        if (InputHelper.readYesNo("View the high score table? (y/n): \n")) {
            table.display();
        }

        if (InputHelper.readYesNo("View the replay? (y/n): \n")) {
            showReplay(results, winner);
        }

    }

    public static GameResult findWinner(ArrayList<GameResult> results) {
        GameResult best = results.get(0);
        for (GameResult result : results) {
            if (result.calculateScore() < best.calculateScore()) {
                best = result;
            }
        }
        return best;
    }

    public static void showReplay(ArrayList<GameResult> results, GameResult winner) {
        for (GameResult result : results) {
            System.out.println("--- Replay: " + result.getPlayerName() + " ---");
            System.out.println("Target Rank: " + Card.rankName(result.getTargetRank()) + ", matches: " +
                    result.getMatchesRequired() + ", guess: " + result.getGuess());
            int found = 0;
            int cardNumber = 0;


            for (Card card : result.getListOfCardsDealt()) {
                cardNumber++;
                if (card.getRankIndex() == result.getTargetRank()) {
                    found++;
                    System.out.println(cardNumber + ": " + card + " matches! Count is now "
                            + found);
                } else {
                    System.out.println(cardNumber + ": " + card + " does not match. Count is still "
                            + found);
                }

            }
            System.out.println("Score: |" + result.getNumberDealt() + " - " +
                    result.getGuess() + "| / " + result.getMatchesRequired()
                    + " = " + String.format("%.1f", result.calculateScore()) + "\n");


        }
        System.out.println("Winner " + winner.getPlayerName() + "\n");
    }


}