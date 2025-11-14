package service;


import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.*;
import java.util.*;
import model.*;



public class BankService {

	private Map<Long,BankAccount> accounts = new HashMap<>();
	private static final String File_Name = "accounts.txt";
	private long nextAccountNumber = 1001;
	
	private void saveAccountsToFile() {
		try(BufferedWriter writer = new BufferedWriter(new FileWriter(File_Name))){
			for(BankAccount account:accounts.values()) {
				
				writer.write(account.toCSV());
				writer.newLine();
			}
		}catch(IOException e) {
			System.out.println("Error saving accounts:" + e.getMessage());
		}
	}
	
	private void loadAccountsFromFile() {
		File file = new File(File_Name);
		if(!file.exists()) return;
		
		long maxAccNo = 1000;
		
		try(BufferedReader reader = new BufferedReader(new FileReader(File_Name))){
			String line;
			while((line = reader.readLine()) != null) {
				String[] parts = line.split("\\|");
				long accNo = Long.parseLong(parts[0]);
				String type = parts[1];
				String name = parts[2];
				String address = parts[3];
				String phone = parts[4];
				long balance = Long.parseLong(parts[5]);
				
				Customer customer = new Customer(name,address,phone);
				BankAccount account = null;
				
				if (type.equalsIgnoreCase("SAVINGS")) {
	                account = new SavingsAccount(accNo, customer, balance);
	            } else if (type.equalsIgnoreCase("CURRENT")) {
	                account = new CurrentAccount(accNo, customer, balance);
	            }
				 if (account != null) {
		                accounts.put(accNo, account);
		            }
		        }
				
				
			}catch(IOException e) {
				System.out.println("Error loading accounts: "+e.getMessage());
		}
		nextAccountNumber = maxAccNo + 1;
	}
	
	public BankService() {
		loadAccountsFromFile();
	}
	public void createAccount(Customer customer,long initialBalance,String type) {
		long accNo = nextAccountNumber++;
		BankAccount account = null;
		
		if(type.equalsIgnoreCase("SAvings")){
			account = new SavingsAccount(accNo,customer,initialBalance);
		}else if(type.equalsIgnoreCase("Current")) {
			account = new CurrentAccount(accNo,customer,initialBalance);
		}
		
		if(account!=null) {
			accounts.put(accNo, account);
			System.out.println("Account created successfully for " + customer.getName());
			saveAccountsToFile();
		}else {
			System.out.println("Invalid account type");
		}
		
	}
	public void checkBalance(long accNo) {
		BankAccount account = accounts.get(accNo);
		if(account!=null) {
			
			System.out.println("Current balance: "+account.getBalance());
			
		}else {
			System.out.println("Account not found");
		}
		
	}
	public  void deposit(long accNo,long amount) {
		BankAccount account = accounts.get(accNo);
		if(account!=null) {
			account.deposit(amount);
			System.out.println("Deposit Succesfull.New balance: "+ account.getBalance());
			saveAccountsToFile();

		}else {
			System.out.println("Account not found");
		}
	}
	public void withDraw(long accNo,long amount) {
		BankAccount account = accounts.get(accNo);
		if(account!=null) {
			try {
				account.withDraw(amount);
				System.out.println("WIthdrawal Successfull.New balance: "+ account.getBalance());
				saveAccountsToFile();

			}catch(Exception e) {
				System.out.println(e.getMessage());
			}
		}else {
			System.out.println("Account not found");
		}
	}
	
	public void viewAccount(long accNo) {
		BankAccount account = accounts.get(accNo);
		if(account!= null) {
			Customer c = account.getCustomer();
            System.out.println("------ Account Details ------");
            System.out.println("Account No: " + account.getAccountNumber());
            System.out.println("Holder Name: " + c.getName());
            System.out.println("Phone: " + c.getPhone());
            System.out.println("Account Type: " + account.getAccountType());
            System.out.println("Balance: ₹" + account.getBalance());
            System.out.println("-----------------------------");
            


			
		}else {
			System.out.println("Account not found");
		}
	}
	
}
