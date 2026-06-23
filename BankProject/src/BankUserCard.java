import java.util.Random;

public class BankUserCard extends BankUserInfo {
    public static final String BLUE = "\u001B[36m";
    public static final String reset = "\u001B[0m";
    public static final String Green = "\u001B[32m";

    private final Random random = new Random();
    private String password;

    public BankUserCard(int age, String firstName, String lastName, String password) {
        super(age, firstName, lastName);
        this.password = password;
    }

    public void setPassword(String password) {
        if (password.length() != 4) {
            System.err.println("Wrong, enter password of 4 digits.");
            System.exit(0);
        } else {
            this.password = password;
        }
    }

    public String getPassword() {
        return password;
    }

    public void displayCard(BankUserCard info) {
        int iban = random.nextInt(99999999) + 10000000;
        int cvv = random.nextInt(999) + 100;
        String fullName = firstName.concat(" ").concat(lastName);
        String finalName = fullName.toUpperCase();

        System.out.println(Green + "--- INFO CARD ---" + reset);
        System.out.println("Full Name: " + BLUE + finalName + reset + "\nIBAN: " + BLUE + "SA" + BLUE + iban + reset + "\nCVV: " + BLUE + cvv + reset);
    }
}