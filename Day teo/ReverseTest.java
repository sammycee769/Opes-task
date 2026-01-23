import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class ReverseTest {

    @Test
    public void testLetterInMiddle() {
        assertEquals("wodr", Reverse.reverseWord("word", 'o'));
    }

    @Test
    public void testLetterAtBeginning() {
        assertEquals("abcdef", Reverse.reverseWord("afedcb", 'a'));
    }

    @Test
    public void testLetterAtEnd() {
        assertEquals("hello", Reverse.reverseWord("hello", 'o'));
    }

    @Test
    public void testLetterNotFound() {
        assertEquals("java", Reverse.reverseWord("java", 'x'));
    }

    @Test
    public void testSingleCharacter() {
        assertEquals("a", Reverse.reverseWord("a", 'a'));
    }
}
