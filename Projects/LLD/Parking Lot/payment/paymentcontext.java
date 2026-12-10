package parking_slot_system;

public class paymentcontext {
	
	double amount;
	paymentstrategy paymentstrategy;
	
	paymentcontext(paymentstrategy paymentstrategy, double amount){
		this.amount = amount;
		this.paymentstrategy = paymentstrategy;
	}
	
	void makepayment() {
		paymentstrategy.proceesPayment(amount);
	}

}
