
import java.text.DecimalFormat;
import java.util.Scanner;


public class Account {
	Scanner input = new Scanner(System.in);
	DecimalFormat moneyFormat = new DecimalFormat("'$'###,##0.00");
	
	/*Set the Customer Number*/
	
	public int setCustomerNumber(int customerNumber) {
		this.customerNumber = customerNumber;
		return customerNumber;
		
	}
	
	/*Get the customer number*/
	
	public int getCustomerNumber() {
		return customerNumber;
		
	}
	
	/*Set the pin number*/
	
	public int setPinNumber(int pinNumber) {
		this.pinNumber=pinNumber;
		return pinNumber;
	}
	
	
	/*Get the pin number*/
	
	public int getPinNumber(){
		return pinNumber;
	}
	
	
	/*get checking account balance*/
	
	public double getCheckingBalance() {
		return checkingBalance;
	}
	
	public double getSavingBalance() {
		return savingBalance;
	}
	
	/*calculate checking account withdrawal*/
	
	public double calcSavingWithdraw(double amount) {
		savingBalance = (savingBalance-amount);
		return savingBalance;
		
	}
	
/*calculate checking account withdrawal*/
	
	public double calcCheckingWithdraw(double amount) {
		checkingBalance = (chekingBalance - amount);
		return checkingBalance;
		
}
	
	/*customer saving account withdraw input*/
	
	
	public void getCheckingWithdrawInput() {
		
		System.out.println("Checking Account Balance: "+ moneyFormat.format(checkingBalance());
		System.out.println("Amount you want to withdraw from Checking Account:");
		double amount = input.nextDouble();
		
		if((checkingBalance - amount) >= 0) {
			
			calcCheckingWithdraw(amount);
			System.out.println("New Checking Account balance:" + moneyFormat.format(checkingSaving()));
			
		}else {
			System.out.println("Balance cannot be negative." + "\n");
		}
		
		
	}
	

	public void getSavingWithdrawInput() {
		
		System.out.println("Saving Account Balance: "+ moneyFormat.format(savingBalance());
		System.out.println("Amount you want to withdraw from Saving Account:");
		double amount = input.nextDouble();
		
		if((savingBalance - amount) >= 0) {
			
			calcSavingingWithdraw(amount);
			System.out.println("New Saving Account balance:" + savingBalance + "\n");
			
		}else {
			System.out.println("Balance cannot be negative." + "\n");
		}
		
		

		public void getCheckingDepositInput() {
			
			System.out.println("Checking Account Balance: "+ moneyFormat.formate(checkingBalance());
			System.out.println("Amount you want to deposit from Checking Account:");
			double amount = input.nextDouble();
			
			if((checkingBalance + amount) >= 0) {
				
				calcCheckingDeposit(amount);
				System.out.println("New Checking Account balance:" + moneyFormat.format(checkingSaving()));
				
			}else {
				System.out.println("Balance cannot be negative." + "\n");
			}
			
			
		}
		
		

		public void getSavingDepositInput() {
			
			System.out.println("Saving Account Balance: "+ moneyFormat.format (savingBalance));
			System.out.println("Amount you want to withdraw from Checking Account:");
			double amount = input.nextDouble();
			
			if((savingBalance + amount) >= 0) {
				
				calcSavingDeposit(amount);
				System.out.println("New Saving Account balance:" + moneyFormat.format(savingBalance));
				
			}else {
				System.out.println("Balance cannot be negative." + "\n");
			}
}
		
	
		
		
	private int customerNumber;
	private int pinNumber;
	private double checkingBalance =0;
	private double savingBalance = 0;
		
		
		
	}
	
	
	
}	
	
	
	
