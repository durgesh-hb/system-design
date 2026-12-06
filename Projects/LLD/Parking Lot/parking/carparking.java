package parking_slot_system;

public class carparking extends parkingspot {
	
	carparking(int spotnumber){
		super(spotnumber, "car");
	}
	
	@Override
	public boolean canpark(vehicle vehicle) {
		return "car".equalsIgnoreCase(vehicle.getVehicleType());
	}

}
