package parking;

import java.util.ArrayList;
import vehicle.vehicle;
import java.util.List;

public class parkingfloor {
	
	List<parkingspot> spot = new ArrayList<>();
	
	int floornumber;
	
	public parkingfloor(int floornumber, int noofcarspot, int noofbikespot){
		this.floornumber = floornumber;
		
		this.spot = new ArrayList<>();
		
		for(int i=0; i<noofcarspot; i++) {
			spot.add(new carparking(i+1));
		}
		
		for(int i=0; i<noofbikespot; i++) {
			spot.add(new bikeparking(noofcarspot+i+1));
		}
	}
	
	public parkingspot findspot(vehicle vehicle) {
		// find spot in one particular floor
		for(parkingspot sp : spot) {
			if(!sp.isoccupied && sp.canpark(vehicle)) {
				return sp;
			}
		}
		return null;
	}
	
	 public List<parkingspot> getParkingSpots() {
	        return spot;
	 }
}