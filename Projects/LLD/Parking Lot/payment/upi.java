package payment;

public class upi implements paymentstrategy{
	
	@Override
	public void proceesPayment(double amount) {
		System.out.println("Paying thorugh UPI = " + amount);
		System.out.println("Payment sucssesfull");

	}

}
