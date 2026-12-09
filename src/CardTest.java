
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CardTest {

    @Test
    public void testGetRank() {
        Card card = new Card("7", "Hearts");

        assertEquals("7", card.getRank());
    }

    @Test
    public void testToString() {
        Card card = new Card("7", "Hearts");

        assertEquals("7 of Hearts", card.toString());
    }

    @Test
    public void testIsSameRankTrue() {
        Card card = new Card("7", "Hearts");

        assertTrue(Card.isSameRank("7", card));
    }

    @Test
    public void testIsSameRankFalse() {
        Card card = new Card("9", "Hearts");

        assertFalse(Card.isSameRank("7", card));
    }

    @Test
    public void testFaceCardRank() {
        Card card = new Card("J", "Spades");

        assertTrue(Card.isSameRank("J", card));
    }
}
