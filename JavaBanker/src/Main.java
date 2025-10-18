import java.util.Scanner;

public class Main {
	
	static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		
		double balance = 0;
		boolean isRunning = true;
		int userChoice;
		
		while(isRunning) {
			System.out.println("***************");
			System.out.println("Banking Program");
			System.out.println("***************");
			System.out.println("1.) Show Balance");
			System.out.println("2.) Deposit");
			System.out.println("3.) Withdraw");
			System.out.println("4.) Exit");
			
			System.out.print("Enter your choice (1-4): ");
			userChoice = scanner.nextInt();
			
			switch(userChoice) {
				case 1 -> showBalance(balance);
				case 2 -> balance = balance + deposit();
				case 3 -> balance = balance - withdraw(balance);
				case 4 -> isRunning = false;
				default -> System.out.println("Invalid choice, enter again.");
			}
			
		}

		System.out.println("=======================================================================================================");
		System.out.println("Thank you for choosing JavaBanker for your banking needs, have a nice day and we hope to see you again!");	
		System.out.println("=======================================================================================================");
		scanner.close();

	}
	
	
	static void showBalance(double balance) {
		System.out.println("***************");
		System.out.printf("$%.2f\n", balance);
	}
	
	static double deposit() {
		
		double amount;
		
		System.out.print("Enter deposit amount: ");
		amount = scanner.nextDouble();
		
		if(amount < 0) {
			System.out.println("Amount cannot be negative");
			return 0;
		}
		else {
			return amount;
		}	
	}
	
	static double withdraw(double balance) {
		
		double amount;
		
		System.out.print("Enter withdraw amount: ");
		amount = scanner.nextDouble();
		
		if(amount < 0) {
			System.out.println("Amount cannot be negative");
			return 0;
		}
		else if(amount > balance) {
			System.out.println("Insufficient funds");
			return 0;
		}
		else {
			return amount;
		}	
	}

}
