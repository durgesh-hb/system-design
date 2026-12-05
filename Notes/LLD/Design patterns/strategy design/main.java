package design_patterns_4;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		upi upi = new upi();
		
		payment payment = new payment(upi);
		payment.makepayment();
		
		
		// without the strategy
		
		PaymentStrategy card = new card();
		card.pay();
	}

}
