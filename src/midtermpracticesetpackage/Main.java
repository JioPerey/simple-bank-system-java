// Main.java
package midtermpracticesetpackage;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		// Prompt the user to immediately create their bank account
		System.out.println("Creating Bank Account...");
		System.out.print("Enter your name: ");
		String customerName = scan.nextLine();
		
		// Creating an instance of BankAccount
		BankAccount bankAccount1 = new BankAccount(customerName);
		
		System.out.println("=== JIO'S ATM ===");
		int choice;
		do {
			displayMenu();
			System.out.print("\nEnter your choice: ");
			choice = scan.nextInt();
			scan.nextLine();
			
			// I used modern switch which is discussed before our Prelim Exam
			switch (choice) {
			    case 1 -> {
			    	System.out.println("Viewing Account Balance...");
			    	bankAccount1.viewAccountBalance();
			    }
			    case 2 ->  {
			    	System.out.println("Depositing...");
			    	System.out.print("Enter amount to deposit: ");
			    	double amount  = scan.nextDouble();
			    	scan.nextLine();
			    	bankAccount1.deposit(amount);
			    }
			    case 3 -> {
			    	System.out.println("Withdrawing...");
			    	System.out.print("Enter amount to withdraw: ");
			    	double amount  = scan.nextDouble();
			    	scan.nextLine();
			    	bankAccount1.withdraw(amount);
			    }
			    case 0 -> {
			    	System.out.println("Exiting...");
			    	System.out.println("Thank you for using Jio's ATM!");
			    	System.out.println("-Jio Perey");
			    }
			    default -> {
			    	System.out.println("Invalid choice.");
			    	System.out.println("Please select an option from the given menu.");
			    }
			}
		} while (choice != 0);
		scan.close();
	}
	
	// Method that displays Bank's Menu
	private static void displayMenu() {
		System.out.println("Menu: ");
		System.out.println("[1] View Account Balance");
		System.out.println("[2] Deposit");
		System.out.println("[3] Withdraw");
		System.out.println("[0] Exit");
	}

}
