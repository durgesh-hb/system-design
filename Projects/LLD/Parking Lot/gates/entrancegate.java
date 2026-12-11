package gates;
import parking.parkinglot;
import parking.parkingspot;
import vehicle.vehicle;
import vehicle.vehicleFactory;

import java.util.Scanner;

public class entrancegate {
	
	parkinglot parkinglot;
	
	public entrancegate(parkinglot parkinglot){
		this.parkinglot = parkinglot;
	}
	
	public void processentrance() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the license number = ");
		String license = sc.next();
		System.out.println("Enter the vehicle type = ");
		String type = sc.next();
		
		vehicle vehicle = vehicleFactory.createvehicle(type, license);
		if(vehicle == null) {
			System.out.println("Parking only allowed for car and bike");
			return;
		}
		
		parkingspot spot = parkinglot.park(vehicle);
		if(spot != null) {
			System.out.println("vehicle parked");
		}else {
			System.out.println("No space for vehicle to park");
		}
		
	}

}
