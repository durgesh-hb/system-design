package parking;

import vehicle.vehicle;

public abstract class parkingspot {

	int spotnumber;
	boolean isoccupied;
	vehicle vehicle;
	String spottype;
	
	parkingspot(int spotnumber, String spottype){
		this.isoccupied = false;
		this.spotnumber = spotnumber;
		this.spottype = spottype;
	}
	
	 public boolean isoccupied() {
	    return isoccupied;
	 }
	 
	 public abstract boolean canpark(vehicle vehicle);

	 void parkvehicle(vehicle vehicle) {
		 if(isoccupied) {
			 throw new IllegalStateException("Place is alreday accupied");
		 }
		 
		 if(!canpark(vehicle)) {
			 throw new IllegalStateException("Cant parking this type");
		 }
		 
		 this.vehicle = vehicle;
		 this.isoccupied = true;
		 
	 }
	 
	 void vacate() {
		 if(!isoccupied) {
			 throw new IllegalStateException("It is already vacant");
		 }
		 
		 this.vehicle = null;
		 this.isoccupied = false;
	 }
	 
	 public int getspotnumber() {
	     return spotnumber;
	 }

	 public vehicle getVehicle() {
	      return vehicle;
	 }
	 
	 @Override
	    public String toString() {
	        return "ParkingSpot{" +
	                "spotNumber=" + spotnumber +
	                ", isOccupied=" + isoccupied +
	                ", vehicle=" + (vehicle != null ? vehicle.getLicensePlate() : "None") +
	                '}';
	    }

	    public String getSpotType() {
	        return spottype;
	    }

}
