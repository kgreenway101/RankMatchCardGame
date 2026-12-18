public class Card {
    private int rank;
    private int suit;

    private static String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10",
            "Jack", "Queen", "King", "Ace"};

    private static String[] suits = {"Clubs",  "Diamonds", "Hearts", "Spades"};


    public Card(int rank, int suit){
        this.rank = rank;
        this.suit = suit;
    }


    public String getRank() {
        return Card.ranks[this.rank];
    }

    public String getSuit() {
        return Card.suits[this.suit];
    }


    public int getRankIndex() {
        return this.rank;
    }

    public static String rankName(int index) {
        return Card.ranks[index];
    }




    public String toString() {
        return getRank() + " of " + getSuit();
    }
}