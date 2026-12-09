package parking_slot_system;

public class carVehicle extends vehicle{

	static final int rate = 50;
	
	public carVehicle(String licensePlate){
		super(licensePlate, "car");
	}

	@Override
	public double calcuateFee(int hourstayed) {
		return rate * hourstayed;
	}
	
	
	

}
