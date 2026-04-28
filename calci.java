import java.util.Scanner;

public class Calci {

    static double add(double a, double b) {
        return a + b;
    }

    static double sub(double a, double b) {
        return a - b;
    }

    static double mul(double a, double b) {
        return a * b;
    }

    static double div(double a, double b) {
        if (b == 0) {
            System.out.println("Cannot divide by zero!");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double x = sc.nextDouble();

        System.out.print("Enter second number: ");
        double y = sc.nextDouble();

        System.out.print("Choose operation (+, -, *, /): ");
        char op = sc.next().charAt(0);

        switch (op) {
            case '+':
                System.out.println("Result = " + add(x, y));
                break;
            case '-':
                System.out.println("Result = " + sub(x, y));
                break;
            case '*':
                System.out.println("Result = " + mul(x, y));
                break;
            case '/':
                System.out.println("Result = " + div(x, y));
                break;
            default:
                System.out.println("Invalid operation");
        }

        sc.close();
    }
}
