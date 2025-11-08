import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import scoalaInformala.Calculator;

public class CalculatorTests {

    @Before
    public void before(){
        System.out.println("I'm running before each test");
    }

    @Test
    public void addPositiveIntegersTest() {
        Calculator calculator = new Calculator();
        int result = calculator.add(1, 4);

        Assert.assertEquals(3, result);
    }




}
