package vehicle;

public class vehicleFactory {
	
	public static vehicle createvehicle(String type, String licensePlate) {
		
		if(type.equalsIgnoreCase("car")) {
			return new carVehicle(licensePlate);
		}else if(type.equalsIgnoreCase("bike")) {
			return new bikeVehicle(licensePlate);
		}
		return null;
	}

}
