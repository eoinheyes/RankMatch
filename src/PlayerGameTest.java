
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerGameTest {

    @Test
    public void testGetRank() {
        PlayerGame game = new PlayerGame(
                "Alex", 0, new double[]{0, 0, 0}, "7", 2, 15
        );

        assertEquals("7", game.getRank());
    }

    @Test
    public void testGetMatchesNeeded() {
        PlayerGame game = new PlayerGame(
                "Alex", 0, new double[]{0, 0, 0}, "7", 3, 15
        );

        assertEquals(3, game.getMatchesNeeded());
    }

    @Test
    public void testGetGuess() {
        PlayerGame game = new PlayerGame(
                "Alex", 0, new double[]{0, 0, 0}, "7", 2, 15
        );

        assertEquals(15, game.getGuess());
    }

    @Test
    public void testInheritsPlayerName() {
        PlayerGame game = new PlayerGame(
                "Alex", 0, new double[]{0, 0, 0}, "7", 2, 15
        );

        assertEquals("Alex", game.getName());
    }

    @Test
    public void testInheritsPlayerScore() {
        PlayerGame game = new PlayerGame(
                "Alex", 5.0, new double[]{0, 0, 0}, "7", 2, 15
        );

        assertEquals(5.0, game.getScore());
    }
}
