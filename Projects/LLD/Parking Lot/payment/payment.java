package payment;

import java.util.Scanner;

public class payment {
	
	Scanner scanner;
	
	public payment(Scanner scanner){
		this.scanner = scanner;
	}
	
	public void proccesspayment(double fee) {
		
		System.out.println("Total fee: " + fee);
	    System.out.println("Choose payment method:");
	    System.out.println("1. Credit Card");
	    System.out.println("2. UPI");
	      
	    int choice = scanner.nextInt();
	    
	    paymentstrategy strategy = null;
	    
	    switch(choice) {
	    case 1: 
	    	strategy = new card();
	    	break;
	    case 2:
	    	strategy = new upi();
	    	break;
	    default:
	    	System.out.println("Invalid choice !!");
	    }
	    
	    paymentcontext context = new paymentcontext(strategy, fee);
	    context.makepayment();
	          
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
