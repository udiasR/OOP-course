package p3;
import java.util.HashSet;


public abstract class Account{
	private static HashSet<Integer> users = new HashSet<Integer>();
	private double balance; 
	private int accNumber; 
	public Account(int a){
		if(users.contains(a)) {
            throw new IllegalArgumentException(
                "It is not possible to create a new account");
        }

        accNumber = a;
        balance = 0.0;

        users.add(a);
	}
	
	
	public void deposit(double sum) { 
		this.balance+=sum;
	}
	public void withdraw(double sum) {
		if(sum > balance) {
			System.out.println("Insufficient balance !!!");
		}else {
			balance-=sum;
		}
	}
	public double getBalance() { 
		return this.balance;
	}
	public int getAccountNumber() { 
		return this.accNumber;
	}
	
	public void transfer(double amount, Account other) {
		if(amount <= balance) {
			this.withdraw(amount);
			other.deposit(amount);
		}else {
			System.out.println("Insufficient balance !!!");
		}
	}
	
	
	public String toString() {
		return "\nID: " + this.accNumber + "\nbalance: "+ this.balance;
	}
	
	
	public final void print() {
		
	// Don’t override this, override the toString method
	System.out.println(toString());
	}
	
	
	public abstract void Update();
	
	
	public abstract boolean equals(Object o);
	
	public int hashCode(){
	    return Integer.hashCode(this.getAccountNumber());
	}
}
