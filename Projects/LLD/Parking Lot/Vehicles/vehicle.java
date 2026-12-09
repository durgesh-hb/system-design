package parking_slot_system;

public abstract class vehicle {

	String licensePlate;
	String vehicleType;
	
	vehicle(String licensePlate, String vehicleType){
		
		this.licensePlate = licensePlate;
		this.vehicleType = vehicleType;
		
	}
	
	public String getLicensePlate() {
		return licensePlate;
	}
	
	public String getVehicleType() {
		return vehicleType;
	}
	
	public abstract double calcuateFee(int hourstayed);
		
	
	
}
