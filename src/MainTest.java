
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testScoreCalcExactGuess() {
        assertEquals(0.0, Main.scoreCalc(10, 10, 2));
    }

    @Test
    public void testScoreCalcGuessTooHigh() {
        assertEquals(2.5, Main.scoreCalc(15, 10, 2));
    }

    @Test
    public void testScoreCalcGuessTooLow() {
        assertEquals(2.5, Main.scoreCalc(5, 10, 2));
    }

    @Test
    public void testScoreCalcDecimal() {
        assertEquals(1.5, Main.scoreCalc(10, 13, 2));
    }

    @Test
    public void testScoreCalcThreeMatches() {
        assertEquals(2.0, Main.scoreCalc(10, 16, 3));
    }

    @Test
    public void testSortByScore() {
        String[] data = {
                "Alice,5.0,4.0,3.0",
                "Bob,2.0,3.0,4.0",
                "Charlie,8.0,6.0,5.0"
        };

        Player[] result = Main.sortByScore(data, 1);

        assertEquals("Bob", result[0].getName());
        assertEquals("Alice", result[1].getName());
        assertEquals("Charlie", result[2].getName());
    }

    @Test
    public void testSortByScoreAlreadySorted() {
        String[] data = {
                "Alex,1.0,2.0,3.0",
                "Ben,2.0,3.0,4.0",
                "Charlie,3.0,4.0,5.0"
        };

        Player[] result = Main.sortByScore(data, 1);

        assertEquals("Alex", result[0].getName());
        assertEquals("Ben", result[1].getName());
        assertEquals("Charlie", result[2].getName());
    }

    @Test
    public void testSortByScoreReverseOrder() {
        String[] data = {
                "Alex,8.0,2.0,3.0",
                "Ben,5.0,3.0,4.0",
                "Charlie,2.0,4.0,5.0"
        };

        Player[] result = Main.sortByScore(data, 1);

        assertEquals("Charlie", result[0].getName());
        assertEquals("Ben", result[1].getName());
        assertEquals("Alex", result[2].getName());
    }

    @Test
    public void testSortByScoreUsesCorrectMatchColumn() {
        String[] data = {
                "Alex,1.0,8.0,3.0",
                "Ben,2.0,3.0,4.0"
        };

        Player[] result = Main.sortByScore(data, 2);

        assertEquals("Ben", result[0].getName());
        assertEquals("Alex", result[1].getName());
    }
}
