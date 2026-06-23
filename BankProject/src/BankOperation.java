import java.util.Scanner;

public class BankOperation {
	
	public static final String BLUE = "\u001B[36m";
    public static final String Green = "\u001B[32m";
    public static final String reset = "\u001B[0m";
    
    private final static Scanner input = new Scanner(System.in);
	private double balance;
	private double[] transactionHistory = new double[5];
	private static int transactionCount = 0;
	
	public BankOperation(double balance) {
		this.balance = balance;
		transactionCount++;
	}
	
	public void deposit(double amount) {
		balance+=amount;
	}
	
	public void deposit(double amount, String note) {
		balance+=amount;
		System.out.println("Deposit Note: " + note);
	}
	
	public void withdraw(double amount) {
		if(amount > balance) {
			System.err.println("This cost is greater than balance.");
		}else {
			balance-=amount;
		}
	}
	
	public void executeWithdraw(double amount) {
	    withdraw(amount);
	    addLog(-amount);
	}
	
	public void depositCash(double[] cashBundles) {
	    double total = 0;
	    for (double note : cashBundles) {
	        total += note;
	    }
	    deposit(total);
	}
	
	
	public void executeTransaction(double amount, String type) {
        if (type.equals("deposit")) {
            deposit(amount);
            addLog(amount);
        }
    }

    private void addLog(double amount) {
        if (transactionCount < transactionHistory.length) {
        	transactionHistory[transactionCount] = amount;
        	transactionCount++;
        }
    }
    
    public void printSummary() {
        for (int i = 0; i < transactionCount; i++) {
            System.out.println(reset+ "Log " + (i + 1) + ":"+ BLUE + " $" + transactionHistory[i]);
        }
    }
	
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public static int getTransactionCount() {
		return transactionCount;
	}
	
	@Override
	public String toString() {
		String str = "balance = "+ BLUE + "$" + balance;
		return str;
	}
}