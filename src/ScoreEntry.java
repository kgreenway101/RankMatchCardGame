public class ScoreEntry implements Comparable<ScoreEntry> {
    private String playerName;
    private int matchesRequired;
    private double score;

    public ScoreEntry(int matchesRequired, String playerName, double score) {
        this.matchesRequired = matchesRequired;
        this.playerName = playerName;
        this.score = score;
    }

    public int getMatchesRequired() {
        return matchesRequired;
    }

    public String getPlayerName() {
        return playerName;
    }

    public double getScore() {
        return score;
    }

    @Override
    public int compareTo(ScoreEntry other) {
        return Double.compare(this.score, other.score);
    }

}
