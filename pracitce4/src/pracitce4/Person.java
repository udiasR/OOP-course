package pracitce4;

public class Person {
	private int balance;
	protected String name; 
	
	Person(String name){
		this.name = name;
	}
	
	{
		this.balance = 0;
	}
	
	public void setBalance(int x) {
		this.balance = x;
	}
	
	public void takeFromBalance(int x) {
		this.balance-=x;
		if(balance < 0) {
			System.out.println("balance is negative");
		}else {
			System.out.println("ok");
		}
	}
	
	public int getBalance() {
		return this.balance;
	}
	
}
