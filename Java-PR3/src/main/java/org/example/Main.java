package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)
    {
        boolean isProgramRun = true;
//        enum mathOperations
//        {
//            Sum,
//            Subtraction,
//            Multiplication,
//            Division,
//            SquareRoot,
//            Involution,
//        }
//        enum programOperations
//        {
//            ChooseOperation,
//            ExitProgram,
//        }

        Scanner input = new Scanner(System.in);

            //Scanner input = new Scanner(System.in);
            try (input)
            {
                while(isProgramRun)
                {
                    System.out.println("Choose the operation you want to perform:" +
                            "\n[0] - Choose math operation\n[1] - Exit program");
                    switch (input.nextInt())
                    {
                        case 0 ->
                        {
                            System.out.println("Choose the operation you want to perform:" +
                                    "\n[0] - Sum\n[1] - Substraction\n[2] - Multiplication\n[3] - Division\n[4] - Square Root\n[5] - Involution\n[Another key] - Return");
                            switch (input.nextInt()) {
                                case 0 -> {
                                    System.out.println("Enter first a value: ");
                                    double a = input.nextDouble();
                                    System.out.println("Enter second a value: ");
                                    double b = input.nextDouble();
                                    System.out.println("Sum = " + Calculator.sum(a, b));
                                }
                                case 1 -> {
                                    System.out.println("Enter first a value: ");
                                    double a = input.nextDouble();
                                    System.out.println("Enter second a value: ");
                                    double b = input.nextDouble();
                                    System.out.println("Difference = " + Calculator.substraction(a, b));
                                }
                                case 2 -> {
                                    System.out.println("Enter first a value: ");
                                    double a = input.nextDouble();
                                    System.out.println("Enter second a value: ");
                                    double b = input.nextDouble();
                                    System.out.println("Product = " + Calculator.multiplication(a, b));
                                }
                                case 3 -> {
                                    System.out.println("Enter first a value: ");
                                    double a = input.nextDouble();
                                    System.out.println("Enter second a value: ");
                                    double b = input.nextDouble();
                                    System.out.println("Quotient = " + Calculator.division(a, b));
                                }
                                case 4 -> {
                                    System.out.println("Enter a value: ");
                                    double a = input.nextDouble();
                                    System.out.println("Square root = " + Calculator.squareRoot(a));
                                }
                                case 5 -> {
                                    System.out.println("Enter first a value: ");
                                    double a = input.nextDouble();
                                    System.out.println("Enter second a value: ");
                                    double b = input.nextDouble();
                                    System.out.println("Involution = " + Calculator.involution(a, b));
                                }
                                default -> System.out.println("Return...");
                            }
                        }
                        case 1 -> {
                            isProgramRun = false;
                        }
                        default -> System.out.println("Unknown input value. Try again");
                    }
                }
            }
            catch (InvalidInputException | ArithmeticException e) {
                System.out.println(e.getMessage() + "\nTry again");
            }
            catch (InputMismatchException e)
            {
                System.out.println("Invalid input. You need to input a number" + "\nTry again");
            }
            finally {
                System.out.println("Notification of completion of request processing");
            }

        }
    }