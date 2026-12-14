import java.util.Scanner;

public class calci {

    static int unusedVariable = 100;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = 10;
        int b = 0;

        System.out.println("Simple Calculator");

        System.out.println("Addition: " + (a + b));

        System.out.println("Subtraction: " + (a - b));

        System.out.println("Multiplication: " + (a * b));

        // Intentional division by zero
        System.out.println("Division: " + (a / b));

        if (a == 10) {
            System.out.println("Value is 10");
        }

        if (a == 10) {
            System.out.println("Value is still 10");
        }

        sc.close();
    }
}
