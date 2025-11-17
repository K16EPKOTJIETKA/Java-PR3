package org.example;

public abstract class Calculator {
    public static double sum(double a, double b)
    {
        return a+b;
    }
    public static double substraction(double a, double b)
    {
        return a-b;
    }
    public static double multiplication(double a, double b)
    {
        return a*b;
    }
    public static double division(double a, double b) throws ArithmeticException
    {
        if(b==0)
            throw new ArithmeticException("Error: Division by zero");
        return a/b;
    }
    public static double squareRoot(double a) throws InvalidInputException {
        if(a<0)
            throw new InvalidInputException("Error: Square root is negative");
        return Math.sqrt(a);
    }
    public static double involution(double a, double b)
    {
        return Math.pow(a,b);
    }

}
