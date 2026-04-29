package basic;

public class Account {
	
	int accountNumber;
	String accountHolderName;
	double accountBalance;
	
	Account(){
		accountNumber = 0;
		accountHolderName = "Unknown";
		accountBalance = 0;
		
		
	}
	
	Account (int accountNumber, String accountHolderName) {
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.accountBalance = 0;
		
		
	}

	void deposit(double money) {
		accountBalance = accountBalance + money;
		System.out.println("deposited amount : " + money);
	}
	
	void withdraw(double money) {
		if(money <= accountBalance) {
			accountBalance = accountBalance - money;
			System.out.println("amount withdrawn : " + money);
		}else {
			System.out.println("insufficient amount");
		}
	}
	
	void checkbalance () {
		System.out.println("current balance : " + accountBalance);
	}
	
	public static void main (String [] args) {
		Account a1 = new Account (100, "Ram");
		
		a1.deposit(5000);
		a1.withdraw(1000);
		a1.checkbalance();
	}
}
