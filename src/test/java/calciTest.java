import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class calciTest {

    @Test
    public void testAddition() {
        assertEquals(30, 10 + 20);
    }

    @Test
    public void testSubtraction() {
        assertEquals(10, 20 - 10);
    }

    @Test
    public void testMultiplication() {
        assertEquals(200, 20 * 10);
    }

    @Test
    public void testDivision() {
        assertEquals(2, 20 / 10);
    }
}
