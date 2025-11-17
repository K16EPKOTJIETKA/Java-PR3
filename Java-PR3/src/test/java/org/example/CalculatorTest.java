package org.example;

import lombok.SneakyThrows;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    @Test
    public void testDivision(){
        double a = 4;
        double b = 2;
        double c = 0;
        double result1 = Calculator.division(a,b);
        double result2 = 0;

        try {
            result2 = Calculator.division(a,c);
        }
        catch (ArithmeticException e) {
            result2 = -1;
        }

        Assertions.assertEquals(2,result1);
        Assertions.assertEquals(-1,result2);

    }

    @Test
    @SneakyThrows
    public void testSquareRoot() {
        double a = 4;
        double b = -1;
        double result1, result2 = 0;
        result1 = Calculator.squareRoot(a);

        try {
            result2 = Calculator.squareRoot(b);
        }
        catch (InvalidInputException e) {
            result2 = -1;
        }
        Assertions.assertEquals(2,result1);
        Assertions.assertEquals(-1,result2);



    }
}
