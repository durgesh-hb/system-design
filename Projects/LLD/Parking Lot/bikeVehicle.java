package parking_slot_system;

public class bikeVehicle extends vehicle {
	
	static final int rate = 30;
	
	bikeVehicle(String licensePlate){
		super(licensePlate, "bike");
	}
	
	@Override
	public double calculateFee(int hourStayed) {
		return rate * hourStayed;
	}

}
