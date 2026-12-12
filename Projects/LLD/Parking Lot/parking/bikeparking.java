package parking;

import vehicle.vehicle;

public class bikeparking extends parkingspot{
	
	bikeparking(int spotnumber){
		super(spotnumber, "bike");
	}
	
	@Override
	public boolean canpark(vehicle vehicle) {
		return "bike".equalsIgnoreCase(vehicle.getVehicleType());
	}																					

}
