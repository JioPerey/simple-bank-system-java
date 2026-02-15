// BankAccount.java
package midtermpracticesetpackage;

public class BankAccount {
	// Declaring Class Fields
	// These attributes are only accessible/visible within this class only
	// 1. Encapsulation
	private int accountNo;
	private String customerName;
	private double accountBalance;
	// I declared it as static so that it doesn't reset to its default
	// value every initialization of new object
	private static int uniqueAccountNo = 12345678;
	
	// Constructor
	public BankAccount(String customerName) {
		// We will auto-assign account number
		this.accountNo = uniqueAccountNo++; // auto-increment
		this.customerName = customerName;
		System.out.println("Bank Account created successfully!\n");	
	}
		
	// Methods
	// These methods are accessible anywhere
	// 2. Controlled Access
	// Method that lets the customer view their current balance
	public void viewAccountBalance() {
		System.out.println("Current Account Balance: " + this.accountBalance + " pesos\n");
	}
	
	// Method that adds amount to accountBalance
	public void deposit(double amount) {
		// Check if entered amount is 100 or more
		if (isValidAmount(amount)) {
			this.accountBalance += amount;
			System.out.println("Deposited Successfully!");
			System.out.println("Amount Deposited: " + amount + " pesos");
			viewAccountBalance();
		} else {
			System.out.println("Minimum Deposit amount is 100 pesos.");
			System.out.println("Please try again.\n");
		}
	}
	
	//Method for withdrawing balance
	public void withdraw(double amount) {
		// Check if entered amount is 100 or more
		if (!isValidAmount(amount)) {
			System.out.println("Minimum Withdraw amount is 100 pesos.");
			System.out.println("Please try again.\n");
			return;
		}
		
		// Check if the customer has enough balance for it to withdraw
		if (hasEnoughBalance(amount)) {
			this.accountBalance -= amount;
			System.out.println("Withdrawal Successful!");
			System.out.println("Amount Withdrawn: " + amount + " pesos");
			viewAccountBalance();
		} else {
			System.out.println("Declined. Insufficient Balance.\n");
		}
		
		// I thought of implementing "Maintaining Balance" wherein customer cannot
		// liquidate his/her accountBalance. But I discontinued it because I realized
		// that it would be an overkill for this particular task
	}
	
	
	// 3. Package-level Access
	// These helper methods are only accessible/visible within the same package
	// Helper method that check if the entered amount is not less than 100
	// I did this because I want my system to implement minimum deposit and withdraw amount
	// because most of the ATM machines doesn't accept or dispense coins
	boolean isValidAmount(double amount) {
		return amount >= 100;
	}
	
	// Method that checks if the customer has enough balance to withdraw
	boolean hasEnoughBalance(double amount) {
		return this.accountBalance >= amount;
	}
	
	
}













