package p3;

public class CheckingAccount extends Account {
	private int cnt = 0;
	private int FREE_TRANSACTIONS = 0;
	private final double deduction = 0.02;
	
	private final double free_amount = 28.02;
	
	public CheckingAccount(int a) {
		super(a);
	}

	public int getCnt() {
		return cnt;
	}
	
	public void setCnt() {
		this.cnt++;
	}

	public int getFREE_TRANSACTIONS() {
		return FREE_TRANSACTIONS;
	}

	public void setFREE_TRANSACTIONS() {
		FREE_TRANSACTIONS+=1;
	}
	
	public void deductFee(double x) {
		if(x > free_amount) {
			super.withdraw(deduction);
		}
	}
	
	public void deductFee() {
		super.withdraw(deduction);
		
	}
	
	@Override
	public void deposit(double sum) { 
		super.deposit(sum);
		this.setCnt();
		this.deductFee(sum);
	}
	
	@Override
	public void withdraw(double sum) {
		super.withdraw(sum);
		this.setCnt();
		this.deductFee(sum);
	}
	
	@Override
	public void Update() {
		this.deductFee();
	}
	
	
	@Override
	public String toString() {
		return "\nAccount type: Checking Account" + super.toString();
	}
	
	@Override
	public boolean equals(Object o) {
		if(o == this)
			return true;
		if(!(o instanceof CheckingAccount))
			return false;
		
		CheckingAccount user = (CheckingAccount) o;
		
		return user.getAccountNumber() == super.getAccountNumber();
	}
	
}
