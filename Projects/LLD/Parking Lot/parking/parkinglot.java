package parking;

import java.util.List;

import vehicle.vehicle;

public class parkinglot {
	
	List<parkingfloor> floor;
	
	public parkinglot(List<parkingfloor> floor){
		this.floor = floor;
	}
	
	// finds entire parking floors one by one
	public parkingspot findspot(vehicle vehicle) {
		for(parkingfloor floor : floor) {
			// this check in one particular floor
			parkingspot spot = floor.findspot(vehicle);
			
			if(spot != null) {
				return spot;
			}
		}
		return null;
	}
	
	public parkingspot park(vehicle vehicle) {
		parkingspot spot = findspot(vehicle);
		if(spot != null) {
			spot.parkvehicle(vehicle);
			System.out.println("Parked successfull at " + spot.getspotnumber());
			return spot;
		}
		return null;
	}
	
	public void vacate(vehicle vehicle, parkingspot spot) {
		if(spot != null && spot.isoccupied() && spot.getVehicle().equals(vehicle)) {
			spot.vacate();
			System.out.println("Vehicle vacate successfull of "
			+ spot.getspotnumber() + spot.getSpotType());
		}else {
			System.out.println("Invalid operation");
		}
	}
	
	public parkingspot findbynumber(int spotnumber) {
		for(parkingfloor floor : floor) {
			for(parkingspot spot : floor.getParkingSpots()) {
				if(spot.getspotnumber() == spotnumber) {
					return spot;
				}
			}
		}
		return null;
	}
	
	

}
