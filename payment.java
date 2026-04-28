import java.util.Scanner;

interface PaymentMethod {
    void pay(double amount);
}

class UPI implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Paid via UPI: ₹" + amount);
    }
}

class CreditCard implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Paid via Credit Card: ₹" + amount);
    }
}

class DebitCard implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Paid via Debit Card: ₹" + amount);
    }
}

class Cash implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Paid in Cash: ₹" + amount);
    }
}

public class Payment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Choose payment method:");
        System.out.println("1. UPI");
        System.out.println("2. Credit Card");
        System.out.println("3. Debit Card");
        System.out.println("4. Cash");

        int choice = sc.nextInt();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();

        PaymentMethod method;

        if(choice == 1)
            method = new UPI();
        else if(choice == 2)
            method = new CreditCard();
        else if(choice == 3)
            method = new DebitCard();
        else
            method = new Cash();

        method.pay(amount);
    }
}
