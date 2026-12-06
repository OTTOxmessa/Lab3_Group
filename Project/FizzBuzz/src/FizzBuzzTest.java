import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class FizzBuzzTest {

    @Test
    public void testNormalNumber() {
        FizzBuzz fb = new FizzBuzz();
        assertEquals("1", fb.convert(1));
        assertEquals("2", fb.convert(2));
    }

    @Test
    public void testFizz() {
        FizzBuzz fb = new FizzBuzz();
        assertEquals("Fizz", fb.convert(3));
        assertEquals("Fizz", fb.convert(6));
    }

    @Test
    void shouldReturnBuzzWhenDivisibleBy5() {
        FizzBuzz fizzBuzz = new FizzBuzz();
        assertEquals("Buzz", fizzBuzz.convert(5));
        assertEquals("Buzz", fizzBuzz.convert(10));
        assertEquals("Buzz", fizzBuzz.convert(100));
    }
}