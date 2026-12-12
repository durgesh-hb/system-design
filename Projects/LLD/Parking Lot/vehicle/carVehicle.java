package vehicle;

public class carVehicle extends vehicle{

	static final int rate = 50;
	
	public carVehicle(String licensePlate){
		super(licensePlate, "car");
	}

	@Override
	public double calculateFee(int hourstayed) {
		return rate * hourstayed;
	}
}
