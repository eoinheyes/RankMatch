public class Deck {

    private final Card[] cards;
    private int topCardIndex;

    public Deck() {
        cards = new Card[52];
        topCardIndex = 0;
        initializeDeck();
        shuffle();
    }

    //This method initializes the deck with 52 cards, one for each combination of rank and suit.
    private void initializeDeck() {
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King", "Ace"};
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};

        int index = 0;
        for (String suit : suits) {
            for (String rank : ranks) {
                cards[index++] = new Card(rank, suit);
            }
        }
    }

    //This method deals a card from the top of the deck. If there are no more cards to deal, it throws an exception.
    public Card dealCard() {
        if (topCardIndex < cards.length) {
            return cards[topCardIndex++];
        } else {
            throw new IllegalStateException("No more cards to deal");
        }
    }
    //This method shuffles the deck of cards using the Fisher-Yates shuffle algorithm.
    public void shuffle() {
        for (int i = 0; i < cards.length; i++) {
            int randomIndex = (int) (Math.random() * cards.length);
            Card temp = cards[i];
            cards[i] = cards[randomIndex];
            cards[randomIndex] = temp;
        }
    }
    public boolean hasCards() {
        return cards != null;
    }
}
