package p3;
import java.util.Vector;


public class Bank {
	private Vector<Account> accounts = new Vector<Account>();
	
	
	void Update() {
		for(int i = 0; i < accounts.size();i++) {
			accounts.get(i).Update();;
		}
	}
	
	public void openAccount(Account newUser) {
		accounts.add(newUser);
	}
	
	
	public void closeAccount(Account user) {
		for(int i = 0; i < accounts.size();i++) {
			if(accounts.get(i).equals(user) && accounts.get(i).hashCode() == user.hashCode()) {
				accounts.remove(i);
				return;
			}
		}
		System.out.println("No such account is found");
	}
	
	public void printAccounts() {
		for(int i = 0; i < accounts.size();i++) {
			accounts.get(i).print();
		}
	}

}
