package com.airtribe.parkingLot;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.airtribe.parkingLot.entity.ParkingSpot;
import com.airtribe.parkingLot.entity.SpotType;
import com.airtribe.parkingLot.entity.Vehicle;
import com.airtribe.parkingLot.entity.VehicleType;
import com.airtribe.parkingLot.service.ParkingService;
import com.airtribe.parkingLot.strategy.DefaultFeeStrategy;
import com.airtribe.parkingLot.strategy.DefaultSpotAllocationStrategy;
import com.airtribe.parkingLot.strategy.FeeStrategy;
import com.airtribe.parkingLot.strategy.SpotAllocationStrategy;

@SpringBootApplication
public class ParkingLotApplication {

	public static void main(String[] args) {
		 Scanner scanner = new Scanner(System.in);

	        List<ParkingSpot> parkingSpots = new ArrayList<>();

	        // Motorcycle Spots
	        parkingSpots.add(new ParkingSpot(1, SpotType.MOTORCYCLE, true));
	        parkingSpots.add(new ParkingSpot(2, SpotType.MOTORCYCLE, true));

	        // Car Spots
	        parkingSpots.add(new ParkingSpot(3, SpotType.CAR, true));
	        parkingSpots.add(new ParkingSpot(4, SpotType.CAR, true));
	        parkingSpots.add(new ParkingSpot(5, SpotType.CAR, true));

	        // Bus Spots
	        parkingSpots.add(new ParkingSpot(6, SpotType.LARGE, true));
	        parkingSpots.add(new ParkingSpot(7, SpotType.LARGE, true));

	        SpotAllocationStrategy allocationStrategy =
	                new DefaultSpotAllocationStrategy();

	        FeeStrategy feeStrategy =
	                new DefaultFeeStrategy();
	        
	        ParkingService parkingService =
	                new ParkingService(
	                        parkingSpots,
	                        allocationStrategy,
	                        feeStrategy);

	        while (true) {
	        	System.out.println("\n========= SMART PARKING LOT =========");

	            System.out.println("1. Check In Vehicle");
	            System.out.println("2. Check Out Vehicle");
	            System.out.println("3. Show Available Spots");
	            System.out.println("4. Show Parking Tickets");
	            System.out.println("5. Exit");

	            System.out.print("Enter Choice : ");

	            int choice = scanner.nextInt();

	            switch (choice) {
	            case 1:

                    scanner.nextLine();

                    System.out.print("Enter Vehicle Number : ");
                    String vehicleNumber = scanner.nextLine();

                    System.out.println("Vehicle Type");

                    System.out.println("1. Motorcycle");
                    System.out.println("2. Car");
                    System.out.println("3. Bus");

                    int typeChoice = scanner.nextInt();

                    VehicleType vehicleType = null;

                    switch (typeChoice) {
                    case 1:
                        vehicleType = VehicleType.MOTORCYCLE;
                        break;

                    case 2:
                        vehicleType = VehicleType.CAR;
                        break;

                    case 3:
                        vehicleType = VehicleType.BUS;
                        break;
                    default:
                        System.out.println("Invalid Vehicle Type");
                        continue;
                    }
                    Vehicle vehicle =
                            new Vehicle(vehicleNumber, vehicleType);

                    parkingService.checkIn(vehicle);

                    break;
	            case 2:

                    System.out.print("Enter Ticket Id : ");

                    int ticketId = scanner.nextInt();

                    parkingService.checkOut(ticketId);

                    break;

                case 3:

                    parkingService.showAvailableSpots();

                    break;

                case 4:

                    parkingService.showAllTickets();

                    break;

                case 5:

                    System.out.println("Thank You");

                    scanner.close();

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
	            }
	        }

	}

}
