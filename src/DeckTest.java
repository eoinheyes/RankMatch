
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.HashSet;
import java.util.Set;

public class DeckTest {

    @Test
    public void testDealCardReturnsCard() {
        Deck deck = new Deck();

        Card card = deck.dealCard();

        assertNotNull(card);
    }

    @Test
    public void testDeckContains52Cards() {
        Deck deck = new Deck();

        int cardsDealt = 0;

        for (int i = 0; i < 52; i++) {
            Card card = deck.dealCard();
            assertNotNull(card);
            cardsDealt++;
        }

        assertEquals(52, cardsDealt);
    }

    @Test
    public void testDeckHasUniqueCards() {
        Deck deck = new Deck();
        Set<String> uniqueCards = new HashSet<>();

        for (int i = 0; i < 52; i++) {
            Card card = deck.dealCard();
            uniqueCards.add(card.toString());
        }

        assertEquals(52, uniqueCards.size());
    }

    @Test
    public void testDealCardAfterDeckEmpty() {
        Deck deck = new Deck();

        for (int i = 0; i < 52; i++) {
            deck.dealCard();
        }

        assertThrows(IllegalStateException.class, () -> {
            deck.dealCard();
        });
    }

    @Test
    public void testHasCardsInitially() {
        Deck deck = new Deck();

        assertTrue(deck.hasCards());
    }
}
