package design_patterns_4;

public class upi implements PaymentStrategy{

	@Override
	public void pay() {
		System.out.println("Paaying through UPI");
	}
	
}
