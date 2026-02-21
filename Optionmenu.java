

import java.io.IOException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Scanner;




public class Optionmenu extends Account{

	Scanner menuInput=new Scanner(System.in);
	DecimalFormat moneyFormat =new DecimalFormat("'$'###,##0.00");
	
	HashMap<Integer,Integer>data = new HashMap<Integer,Integer>();
	
	/*validate login information customer number and pin number*/

	public void getLogin()throws IOException{
		int x;
		do {
			
			try {
				data.put(944601,1035);
				data.put(944411,3177);
				data.put(85411,8547);
				
				System.out.println("Welcome to ATM Project");
				System.out.println("Enter your Customer Number");
				setCustomerNumber(menuInput.nextInt());
				
				System.out.println("Enter your Pin Number:");
				setPinNumber(menuInput.nextInt());
			}
			catch(Exception e){
				
				System.out.println("\n" + "Invalid character(s).Only numbers."+"\n");
				x=2;
			}
            for(java.util.Map.Entry<Integer, Integer> entry : data.entrySet()){
            	Object getPinNumber;
				if(entry.getKey() == getCustomerNumber() && entry.getValue() == getPinNumber)
            		getAccountType();
            	
            }
				
		;

		System.out.println("\n"+ "Wrong Customer Number or Pin Number."+"\n");	
						
		} while(x==1);
			
	}

/*Display Account type menu with selection*/


   public void getAccountType() {
	System.out.println("Select the Account you want to access:");
	System.out.println("Type 1 - Checking Account");
	System.out.println("Type 2 - Saving Account");
	System.out.println("Type 3 - Exit");
	System.out.println("Choice:");
	
	selection = menuInput.nextInt();
	
	switch(selection) {
	
	case 1:
		getChecking();
		break;
		
	case 2:
		getSaving();
		break;
		
	case 3:	
		System.out.println("Thank You for using this ATM, bye.");
		break;
		
	default:
		System.out.println("\n" + "Invalid Choice" + "\n");
		getAccountType();
	
	}
	
	
}
   
   /*Display Checking Account menu with selection*/
   
   public void getChecking() {
	   
	   System.out.println("Checking Account: ");
	   System.out.println("Type 1 - View Balance");
	   System.out.println("Type 1 - Withdraw Funds");
	   System.out.println("Type 1 - Deposit Funds");
	   System.out.println("Type 1 - Exit");
	   System.out.println("Choice: ");
	   
	   selection=menuInput.nextInt();
	   
	   switch(selection) {
	   
	   case 1:
		   System.out.println("Type 1 - Checking Account Balance:" + moneyFormat.format(getCheckingBalance()));
		   getAccountType();
		   break;
		   
	   case 2:
		   getCheckingWithdrawInput();
		   getAccountType();
		   break;
		   
	   case 3:
		   getCheckingDepositInput();
		   getAccountType();
		   break;
	   
	   case 4:
		   System.out.println("Thank You for using this ATM,bye.");
		   break;
		   
		default:
			ystem.out.println("\n" + "Invalid Choice" + "\n");
			getChecking();
			
		   
		   
	   }
	   
   }
   
   private void getCheckingDepositInput() {
	// TODO Auto-generated method stub
	
}

   /*Display saving account menu with selection*/   
   

   public void getSaving() {
	   
	   System.out.println("Saving Account: ");
	   System.out.println("Type 1 - View Balance");
	   System.out.println("Type 1 - Withdraw Funds");
	   System.out.println("Type 1 - Deposit Funds");
	   System.out.println("Type 1 - Exit");
	   System.out.println("Choice: ");
	   
	   selection=menuInput.nextInt();
	   
	   switch(selection) {
	   
	   case 1:
		   System.out.println("Type 1 - Checking Account Balance:" + moneyFormat.format(getSavingBalance()));
		   getAccountType();
		   break;
		  
	   case 2:
		   getSavingWithdrawInput();
		   getAccountType();
		   break;
		   
	   case 3:
		   getSavingDepositInput();
		   getAccountType();
		   break;
	   
	   case 4:
		   System.out.println("Thank You for using this ATM,bye.");
		   break;
		   
		default:
			ystem.out.println("\n" + "Invalid Choice" + "\n");
			getSaving();
			
		   
		   
	   }
	   
   }
   private void getSavingDepositInput() {
	// TODO Auto-generated method stub
	
}
   int selection;
   
   
   
   
}











