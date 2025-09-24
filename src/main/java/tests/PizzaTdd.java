import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Pizza1Test {

    @Test
    void testCaseOneWith3Guests() {
        Pizza1 pizza = new Pizza1();
        String result = pizza.pizzaCalculationForCaseOne(3);
        assertEquals("The remaining pizza is 1. Your price is: 2500", result);
    }

    @Test
    void testCaseOneWith6Guests() {
        Pizza1 pizza = new Pizza1();
        String result = pizza.pizzaCalculationForCaseOne(6);
        assertEquals("The remaining pizza is 2. Your price is: 5000", result);
    }

    @Test
    void testCaseTwoWith5Guests() {
        Pizza1 pizza = new Pizza1();
        String result = pizza.pizzaCalculationForCaseTwo(5);
        assertEquals("The remaining pizza is 1. Your price is: 2900", result);
    }

    @Test
    void testCaseThreeWith10Guests() {
        Pizza1 pizza = new Pizza1();
        String result = pizza.pizzaCalculationForCaseThree(10);
        assertEquals("The remaining pizza is 6. Your price is: 7800", result);
    }

    @Test
    void testCaseFourWith15Guests() {
        Pizza1 pizza = new Pizza1();
        String result = pizza.pizzaCalculationForCaseFour(15);
        assertEquals("The remaining pizza is 9. Your price is: 10000", result);
    }
}
