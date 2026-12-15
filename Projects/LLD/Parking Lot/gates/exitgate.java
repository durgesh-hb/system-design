package gates;
import parking.parkinglot;
import parking.parkingspot;
import payment.payment;
import vehicle.vehicle;

public class exitgate {
	
	parkinglot parkinglot;
	payment payment;
	
	 public exitgate(parkinglot parkinglot, payment payment) {
	        this.parkinglot = parkinglot;
	        this.payment = payment;
	 }
	 
	 public void proccesexit(int spotnumber, int hourstayed) {
		 
		 parkingspot spot = parkinglot.findbynumber(spotnumber);
		 
		 if(spot == null || !spot.isoccupied()) {
	            System.out.println("Invalid or vacant spot!");
	            return;
	     }
		 
		 vehicle vehicle = spot.getVehicle();
		 if(vehicle == null) {
			 System.out.println("No vehicle found in the spot!");
			 return;
		 }

		 double fee = vehicle.calculateFee(hourstayed);

		 payment.proccesspayment(fee);
		 
		// Vacate the spot after payment
		 parkinglot.vacate(vehicle, spot);
	 }

}
