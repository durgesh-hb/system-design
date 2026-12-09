package parking_slot_system;

public class vehicleFactory {
	
	public vehicle createvehicle(String type, String licensePlate) {
		
		if(type.equalsIgnoreCase("car")) {
			return new carVehicle(licensePlate);
		}else if(type.equalsIgnoreCase("bike")) {
			return new bikeVehicle(licensePlate);
		}
		return null;
	}

}
