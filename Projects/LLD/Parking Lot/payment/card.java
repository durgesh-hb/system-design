package payment;

public class card implements paymentstrategy{

	@Override
	public void proceesPayment(double amount) {
		System.out.println("Paying thorugh card = " + amount);
		System.out.println("Payment sucssesfull");
	}
	
}
