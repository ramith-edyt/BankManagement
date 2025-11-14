package model;

public class SavingsAccount extends BankAccount{

	
	private static final double minBalance = 500.0;
	
	public SavingsAccount(long accNo,Customer c,long balance) {
		super(accNo,c,balance);
	}

	

	@Override
	public void withDraw(double amount) throws Exception {
		if(balance-amount<minBalance) {
			throw new Exception("❌ Insufficient funds! Minimum balance must be ₹" + minBalance);
		}
		balance -= amount;
	}
	@Override
	public String getAccountType() {
		return "Savings";
	}

}
