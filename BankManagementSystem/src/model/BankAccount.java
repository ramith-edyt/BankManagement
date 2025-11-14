package model;

public abstract class BankAccount {
	protected long accountNumber;
	protected Customer customer;
	protected long balance;

	public BankAccount(long accountNumber, Customer customer, long balance) {
		this.accountNumber = accountNumber;
		this.customer = customer;
		this.balance = balance;
	}

	public void deposit(double amount) {
		if (amount > 0) {
			balance += amount;
		} else {
			System.out.println("Deposit amount must be positive");

		}
	}

	public abstract void withDraw(double amount) throws Exception;
	public abstract String getAccountType();
	
	public long getAccountNumber() {return accountNumber;}
	public Customer getCustomer() {return customer;}
	public long getBalance() {return balance;}
	@Override
	public String toString() {
		return "Account#"+accountNumber+"["+getAccountType()+"] - " + customer.getName() +"-Balance:₹"+balance;
		
		
	}

	public String toCSV() {
		return accountNumber + "|" + getAccountType() + "|" +customer.toCSV() + "|" + balance;
	}

}

