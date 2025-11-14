package app;
import java.util.*;
import model.*;
import service.*;

public class Main {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		BankService bankService = new BankService();
		boolean running = true;
		
		 System.out.println("=====================================");
	        System.out.println("   🏦 Welcome to Simple Bank System");
	        System.out.println("=====================================");
	        
	        while(running) {
	        	System.out.println("\nChoose an option:");
	            System.out.println("1. Create Account");
	            System.out.println("2. Deposit Money");
	            System.out.println("3. Withdraw Money");
	            System.out.println("4. Check Balance");
	            System.out.println("5. View Account Details");
	            System.out.println("6. Exit");
	            System.out.print("Enter your choice: ");	
	            
	            
	            int choice = sc.nextInt();
	            sc.nextLine();
	            
	            switch(choice) {
	            case 1:
	            	
	            	
	            	System.out.println("Enter name: ");
	            	String name = sc.nextLine();
	            	
	            	System.out.println("Enter phone:  ");
	            	String phone = sc.nextLine();
	            	
	            	System.out.println("Enter address:  ");
	            	String address = sc.nextLine();
	            	
	            	
	            	System.out.println("Enter initial balance: ");
	            	long balance = sc.nextLong();
	            	
	            	sc.nextLine();
	            	System.out.println("Enter account type (Savings/Current): ");
	            	String type = sc.nextLine();
	            	
	            	Customer customer = new Customer(name,address,phone);
	            	bankService.createAccount( customer, balance, type);
	            	break;
	            	
	            case 2:
	            	System.out.println("Enterr account number: ");
	            	long accNo = sc.nextLong();
	            	System.out.println("Enter amount to deposit");
	            	long deposit = sc.nextLong();
	            	bankService.deposit(accNo, deposit);
	            	break;
	            	
	            case 3:
	            	System.out.println("Enter account number");
	            	accNo = sc.nextLong();
	            	System.out.println("Enter amount to withdraw");
	            	long withdraw = sc.nextLong();
	            	bankService.withDraw(accNo, withdraw);
	            	break;
	            	
	            case 4:
	            	System.out.println("Enter account number");
	            	accNo = sc.nextLong();
	            	bankService.checkBalance(accNo);
	            	break;
	            	
	            case 5:
	            	System.out.println("Enter account number");
	            	accNo = sc.nextLong();
	            	bankService.viewAccount(accNo);
	            	break;
	            case 6:
	            	System.out.println("THank you for using this system.");
	            	running = false;
	            	break;
	            default:
	            	System.out.println("Invalid choice.Try again");
	            	
	            }
	            
	        }
	        sc.close();
	}

}
