import java.util.Scanner;

class DivisionByZeroException extends Exception {

    DivisionByZeroException(String message) {

        super(message);

    }

}

public class DivisionExceptionDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter numerator: ");

            int a = sc.nextInt();

            System.out.print("Enter denominator: ");

            int b = sc.nextInt();

            if (b == 0) {

                throw new DivisionByZeroException("Division by zero is not allowed");

            }

            int result = a / b;

            System.out.println("Result: " + result);

        } catch (DivisionByZeroException e) {

            System.out.println("Custom Exception Caught: " + e.getMessage());

        } catch (ArithmeticException e) {

            System.out.println("Arithmetic Exception Caught");

        } finally {

            System.out.println("Finally block executed");

            sc.close();

        }

    }

}