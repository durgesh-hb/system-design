package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import gates.entrancegate;
import gates.exitgate;
import parking.parkingfloor;
import parking.parkinglot;
import payment.payment;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);

		parkingfloor floor = new parkingfloor(1, 1, 2);
		
		List<parkingfloor> floors = new ArrayList<>();
		floors.add(floor);
		
		parkinglot parkinglot = new parkinglot(floors);
		
		payment payment = new payment(sc);
		
		entrancegate entrancegate = new entrancegate(parkinglot);
		exitgate exitgate = new exitgate(parkinglot, payment);
		
		System.out.println("\n=========================================");
	    System.out.println("   Welcome to the Parking Lot System!   ");
	    System.out.println("=========================================");
	    
	    boolean exit = false;
	    
	    while(!exit) {
	
	    	showmenu();
	    	
	    	int choice = getUserChoice(sc);
	    	
	    	switch(choice) {
		    	case 1: 
		    		parkvehicle(entrancegate);
		    		break;
		    	case 2: 
		    		vacatevehicle(exitgate, sc);
		    		break;
		    	case 3:
		    		exit = true;
		    		break;
		    	default:
                    System.out.println("Invalid option! Please try again");
                    break;
		    		
	    	}
	    	
	    }
	    
	}
	
	 private static int getUserChoice(Scanner scanner) {
	        return scanner.nextInt();
	   }
	
	private static void showmenu() {
        System.out.println("\n******************************************************");
        System.out.println("Please choose an option from below:");
        System.out.println("1. Park a vehicle");
        System.out.println("2. Vacate a vehicle spot");
        System.out.println("3. Exit the system");
        System.out.println("******************************************************");
    }
	
	private static void parkvehicle(entrancegate entrancegate) {
		
		entrancegate.processentrance();
		
	}
	
	private static void vacatevehicle(exitgate exitgate, Scanner sc) {
		
		 System.out.println("Enter the spot number to vacate: ");
	     int spotNumber = sc.nextInt();
	     System.out.println("Enter the number of hours the vehicle stayed: ");
	     int hoursStayed = sc.nextInt();
	     exitgate.proccesexit(spotNumber, hoursStayed);
		
	}

}