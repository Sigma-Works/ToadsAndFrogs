import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class Testing {
    @Test
    @DisplayName("STUDENT TEST CASE - Win Condition")
    public void firstCaseTest() {
        ToadsAndFrogs game = new ToadsAndFrogs();


        game.makeMove("1");
        game.makeMove("5");
        game.makeMove("0");
        game.makeMove("6");
        game.makeMove("2");
        game.makeMove("4");
        game.makeMove("3");
        game.makeMove("5");
        game.makeMove("4");
        game.makeMove("2");
        game.makeMove("5");
        game.makeMove("3");
        game.makeMove("1");
        game.makeMove("2");

        assertEquals(2, game.getWinner());

    }

    @Test
    @DisplayName("STUDENT TEST CASE - Illegal Move")
    public void secondCaseTest() {
        ToadsAndFrogs game = new ToadsAndFrogs();

        assertThrows(IllegalArgumentException.class, () -> {
            
            game.makeMove("0");
        }, "IllegalArgumentException not thrown for illegal move");
    }
}
