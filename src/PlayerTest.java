
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    @Test
    public void testGetName() {
        Player player = new Player("Alex", 0, new double[]{0, 0, 0});

        assertEquals("Alex", player.getName());
    }

    @Test
    public void testGetScore() {
        Player player = new Player("Alex", 5.0, new double[]{0, 0, 0});

        assertEquals(5.0, player.getScore());
    }

    @Test
    public void testSetScore() {
        Player player = new Player("Alex", 0, new double[]{0, 0, 0});

        player.setScore(3.5);

        assertEquals(3.5, player.getScore());
    }

    @Test
    public void testGetScores() {
        double[] scores = {1.0, 2.0, 3.0};
        Player player = new Player("Alex", 0, scores);

        assertArrayEquals(scores, player.getScores());
    }

    @Test
    public void testGetSpecifiedScore2Matches() {
        Player player = new Player("Alex", 0, new double[]{1.0, 2.0, 3.0});

        assertEquals(1.0, player.getSpecifiedScore(2));
    }

    @Test
    public void testGetSpecifiedScore3Matches() {
        Player player = new Player("Alex", 0, new double[]{1.0, 2.0, 3.0});

        assertEquals(2.0, player.getSpecifiedScore(3));
    }

    @Test
    public void testGetSpecifiedScore4Matches() {
        Player player = new Player("Alex", 0, new double[]{1.0, 2.0, 3.0});

        assertEquals(3.0, player.getSpecifiedScore(4));
    }

    @Test
    public void testSetSpecifiedScore() {
        Player player = new Player("Alex", 0, new double[]{1.0, 2.0, 3.0});

        player.setSpecifiedScore(2, 0.5);

        assertEquals(0.5, player.getSpecifiedScore(2));
    }

    @Test
    public void testSetSpecifiedScoreUpdatesArray() {
        Player player = new Player("Alex", 0, new double[]{1.0, 2.0, 3.0});

        player.setSpecifiedScore(3, 1.5);

        assertEquals(1.5, player.getScores()[1]);
    }

    @Test
    public void testToString() {
        Player player = new Player("Alex", 0, new double[]{1.0, 2.0, 3.0});

        assertEquals("Alex has scores of [1.0, 2.0, 3.0]", player.toString());
    }
}
