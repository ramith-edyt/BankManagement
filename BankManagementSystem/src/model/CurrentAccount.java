package model;

public class CurrentAccount extends BankAccount {
	
	public static final double OVER_DRAFT = 10000.0;
	
	public CurrentAccount(long accNO,Customer c,long balance) {
		super(accNO,c,balance);
	}
	
	@Override
	public void withDraw(double amount) throws Exception{
		if(balance-amount< -OVER_DRAFT) {
            throw new Exception("❌ Overdraft limit exceeded! You can only go up to ₹" + OVER_DRAFT);

		}
		balance-=amount;
	}
	
	@Override
	public String getAccountType() {
		return "Current";
	}
	
	

}
