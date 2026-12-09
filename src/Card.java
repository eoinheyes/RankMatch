public class Card {
    private final String rank;
    private final String suit;
    public Card(String rank, String suit) {
        this.rank = rank;
        this.suit = suit;
    }
    //Getters
    public String getRank() {
        return rank;
    }

    //Setters
    public String toString() {
        return rank + " of " + suit;
    }

    public static boolean isSameRank(String rank, Card card) {
        return card.getRank().equals(rank);
    }
}
