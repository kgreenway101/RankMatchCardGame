import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class InputHelperTest {
    @Test
    public void validRanks() {
        assertAll(
                () -> assertEquals(11, InputHelper.rankIndexFromInput("k")),
                () -> assertEquals(12, InputHelper.rankIndexFromInput("ace")),
                () -> assertEquals(8, InputHelper.rankIndexFromInput("10"))
        );
    }

    @Test
    public void invalidRanksReturnMinusOne() {
        assertAll(
                () -> assertEquals(-1, InputHelper.rankIndexFromInput("1")),
                () -> assertEquals(-1, InputHelper.rankIndexFromInput("")),
                () -> assertEquals(-1, InputHelper.rankIndexFromInput("Z"))
        );
    }
}
