import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzTest {
    @Test
    void shouldReturnNumberAsStringForNormalNumbers() {
        FizzBuzz fb = new FizzBuzz();
        assertEquals("1", fb.convert(1));
        assertEquals("2", fb.convert(2));
    }

    @Test
    void shouldReturnFizzForMultiplesOfThree() {
        FizzBuzz fb = new FizzBuzz();
        assertEquals("Fizz", fb.convert(3));
        assertEquals("Fizz", fb.convert(6));
    }

    @Test
    void shouldReturnBuzzForMultiplesOfFive() {
        FizzBuzz fb = new FizzBuzz();
        assertEquals("Buzz", fb.convert(5));
        assertEquals("Buzz", fb.convert(10));
    }

    @Test
    void shouldReturnFizzBuzzForMultiplesOfThreeAndFive() {
        FizzBuzz fb = new FizzBuzz();
        assertEquals("FizzBuzz", fb.convert(15));
        assertEquals("FizzBuzz", fb.convert(30));
    }
}
