package operations_add_sub;

import static org.junit.jupiter.api.Assertions.*; // [cite: 59]
import org.junit.jupiter.api.Test; // [cite: 60]

public class AddTwoNumberTest {

    @Test // [cite: 62]
    void testAdd() {
        AddTwoNumber calc = new AddTwoNumber(); // [cite: 65]
        int result = calc.add(2, 3); // [cite: 66]
        // Addition should return 5 [cite: 67]
        assertEquals(5, result, "Addition should return 5"); 
    }

    @Test // [cite: 69]
    void testSubtract() {
        AddTwoNumber calc = new AddTwoNumber(); // [cite: 72]
        int result = calc.subtract(2, 3); // [cite: 73]
        // Subtraction should return -1 [cite: 74]
        assertEquals(-1, result, "Subtraction should return -1"); 
    }
}