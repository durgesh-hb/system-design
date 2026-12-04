package design_patterns_4;

public class card implements PaymentStrategy {
	
	@Override
	public void pay() {
		System.out.println("Paying Through card");
	}

}
