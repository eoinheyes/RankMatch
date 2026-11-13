public class Card {
    private String rank;
    private String suit;
    public Card(String rank, String suit) {
        this.rank = rank;
        this.suit = suit;
    }
    //Getters
    public String getRank() {
        return rank;
    }
    public String getSuit() {
        return suit;
    }
    //Setters
    public void setRank(String rank) {
        this.rank = rank;
    }
    public void setSuit(String suit) {
        this.suit = suit;
    }
    public String toString() {
        return rank + " of " + suit;
    }
    public boolean isBiggerThan(Card otherCard) {
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};
        int thisRankIndex = -1;
        int otherRankIndex = -1;
        for (int i = 0; i < ranks.length; i++) {
            if (this.rank.equals(ranks[i])) {
                thisRankIndex = i;
            }
            if (otherCard.getRank().equals(ranks[i])) {
                otherRankIndex = i;
            }
        }
        return thisRankIndex > otherRankIndex;
    }
    public static boolean isSameRank(String rank, Card card) {
        return card.getRank().equals(rank);
    }
}
