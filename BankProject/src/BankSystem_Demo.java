import java.util.*;

public class BankSystem_Demo {

    public static final String BLUE = "\u001B[36m";
    public static final String Green = "\u001B[32m";
    public static final String reset = "\u001B[0m";
    private final static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            double[] deposits = {500, 500, 500};

            BankUserCard user = new BankUserCard(25, "Ahmed", "Ali", "1234");
            BankOperation account = new BankOperation(0.0);

            user.displayCard(user);

            System.out.println(Green + "\n--- TRANSACTIONS ---");

            System.out.print(reset + "Enter amount: " + BLUE);
            double deposit = input.nextDouble();

            System.out.print(reset);
            account.executeTransaction(deposit, "deposit");

            account.deposit(0.0, "Salary");
            account.withdraw(2500);

            account.depositCash(deposits);

            System.out.println(Green + "\n--- TRANSACTION SUMMARY ---" + reset);
            account.printSummary();

            System.out.println(Green + "\n--- TRANSACTION COUNT ---");
            System.out.println(reset + "Transaction Count: " + BLUE + BankOperation.getTransactionCount() + reset);

            System.out.println(Green + "\n--- FINAL STATUS ---" + reset);
            System.out.println(account.toString());

        } catch (InputMismatchException e) {
            System.err.println(reset + "Please, use digit.");
        }

    }

}