package p3;

public class SavingsAccount extends Account {
	private double interestRate;

	public SavingsAccount(int a, double interestRate) {
		super(a);
		this.setInterestRate(interestRate);
	}
	

	public double getInterestRate() {
		return interestRate;
	}

	public void setInterestRate(double interestRate) {
		this.interestRate = interestRate;
	}

	
	public void addInterest() {
		super.deposit(getBalance() * interestRate);
	}
	
	@Override
	public void Update() {
		this.addInterest();
	}
	
	
	@Override
	public String toString() {
		return "\nAccount type: SavingsAccount" + super.toString();
	}
	
	
	@Override
	public boolean equals(Object o) {
		if(o == this)
			return true;
		if(!(o instanceof SavingsAccount))
			return false;
		
		CheckingAccount user = (CheckingAccount) o;
		
		return user.getAccountNumber() == super.getAccountNumber();
	}
}
