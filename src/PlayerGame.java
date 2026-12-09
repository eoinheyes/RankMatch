public class PlayerGame extends Player {
    private final String rank;
    private final int matchesNeeded;
    private final int guess;

    public PlayerGame(String name, double score, double[] scores, String rank, int matchesNeeded, int guess) {
        super(name, score, scores);
        this.rank = rank;
        this.matchesNeeded = matchesNeeded;
        this.guess = guess;
    }

    //Getters
    public String getRank() {
        return rank;
    }

    public int getMatchesNeeded() {
        return matchesNeeded;
    }

    public int getGuess() {
        return guess;
    }

}
