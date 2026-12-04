package design_patterns_4;

public class payment { // context class
	
	PaymentStrategy strategy;
	
	payment(PaymentStrategy strategy){
		this.strategy=strategy;
	}
	
	void makepayment() {
		strategy.pay();
	}

}
