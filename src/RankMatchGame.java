import java.util.Random;

public class RankMatchGame {

    public GameResult playGame(String playerName, int targetRank, int matchesRequired, int guess) {
        Deck deck = new Deck();
        GameResult result = new GameResult(playerName, targetRank, matchesRequired, guess);

        int found = 0;

        while (found < matchesRequired) {
            Card card = deck.deal();
            if (card == null) {
                break;
            }
            result.addCard(card);

            if (card.getRankIndex() == targetRank) {
                found++;
                System.out.println(result.getNumberDealt() + ": " + card + " matches! Count is now "
                + found);

            } else {
                System.out.println(result.getNumberDealt() + ": " + card + " does not match. Count is still "
                + found);
            }


        }
        return result;
    }

    public GameResult playOneGame(int PlayerNumber){
        System.out.println("--- Player " + PlayerNumber + "---");
        int rank;
        int matches;
        int guess;
        String name = InputHelper.readName("Enter your name: ");
        if (name.equalsIgnoreCase("Computer")) {
            Random rand = new Random();
            rank = rand.nextInt(13);
            matches = rand.nextInt(2, 5);
            guess = computerGuess(matches);
            System.out.println("Computer chose rank " + Card.rankName(rank) + ", requiring " + matches + " matches, and guessed " + guess + " cards.");
        } else {
            rank = InputHelper.readRank("Enter your rank: ");
            matches = InputHelper.readIntInRange("Enter the number of matches required (2-4): ", 2, 4);
            guess = InputHelper.readIntInRange("Enter your guess for the number of cards dealt (1-52): ", matches, 52);
        }


        GameResult result = playGame(name, rank, matches, guess);
        System.out.println(name + " Guessed " + guess + " cards before finding " + matches + " matches of rank " + Card.rankName(rank) + ".");
        System.out.println("Actual cards dealt: " + result.getNumberDealt());
        System.out.println("Score: " + String.format("%.1f", result.calculateScore()));
        System.out.println("Calculation: |" + result.getNumberDealt() + " / " + result.getGuess() + " = " +
                String.format("%.1f", result.calculateScore()) + "|");
        System.out.println(name + "'s final score for this turn is " + String.format("%.1f", result.calculateScore()) + "\n");
        return result;
    }



    public int computerGuess(int matches) {
        int expected = (int) Math.round(matches * 53.0 / 5);
        return expected;
    }


}

