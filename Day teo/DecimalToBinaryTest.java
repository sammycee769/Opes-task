import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DecimalToBinaryTest{
    @Test
    public void testThatMethoReturnsValidInput(){
    assertEquals(DecimalToBinary.toBinary(10),"1010");  
    }

    @Test
    public void testThatMethoReturnsValidInputWithNegativeNumers(){
    assertEquals(DecimalToBinary.toBinary(-10),"1010");  
    }

    @Test
    public void testThatMethoReturnsZeroWithZeros(){
    assertEquals(DecimalToBinary.toBinary(0),"0");  
    }

    @Test
    public void testThatMethoReturnsValidInputWithHigNumbers(){
    assertEquals(DecimalToBinary.toBinary(100),"1100100");  
    }

    @Test
    public void testThatMethoReturnsValidInputWithMediumNumbers(){
    assertEquals(DecimalToBinary.toBinary(20),"10100");  
    }
}

