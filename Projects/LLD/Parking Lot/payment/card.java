package parking_slot_system;

public class card implements paymentstrategy{

	@Override
	public void proceesPayment(double amount) {
		System.out.println("Paying thorugh card = " + amount);
		System.out.println("Payment sucssesfull");
	}
	
}
