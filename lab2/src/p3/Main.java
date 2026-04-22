package p3;

public class Main {

	public static void main(String[] args) {
		 Bank bank = new Bank();

	        // Create test accounts
	        Account a1 = new SavingsAccount(101, 0.05);
	        Account a2 = new CheckingAccount(102);

	        Account a3 = new SavingsAccount(103, 0.03);

	        // Open accounts
	        bank.openAccount(a1);
	        bank.openAccount(a2);
	        bank.openAccount(a3);

	        // Test deposit
	        a1.deposit(1000);
	        a2.deposit(500);

	        // Test withdraw
	        a1.withdraw(200);
	        a2.withdraw(50);

	        // Test transfer
	        a1.transfer(100, a2);

	        // Update system (interest + fee)
	        bank.Update();

	        // Print accounts
	        bank.printAccounts();

	        // Close account test
	        bank.closeAccount(a2);

	        System.out.println("\n        AFTER CLOSING ACCOUNT:");
	        bank.printAccounts();
	        
	        bank.Update();
	        System.out.println("\n        AFTER UPDATE:");
	        bank.printAccounts();

	}

}
