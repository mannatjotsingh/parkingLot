package com.airtribe.parkingLot.strategy;

import java.util.List;

import com.airtribe.parkingLot.entity.ParkingSpot;
import com.airtribe.parkingLot.entity.SpotType;
import com.airtribe.parkingLot.entity.Vehicle;
import com.airtribe.parkingLot.entity.VehicleType;

public class DefaultSpotAllocationStrategy implements SpotAllocationStrategy {

	@Override
	public ParkingSpot allocateSpot(Vehicle vehicle, List<ParkingSpot> parkingSpots) {
		SpotType requiredSpot = null;

		if (vehicle.getVehicleType() == VehicleType.MOTORCYCLE) {
			requiredSpot = SpotType.MOTORCYCLE;
		} else if (vehicle.getVehicleType() == VehicleType.CAR) {
			requiredSpot = SpotType.CAR;
		} else if (vehicle.getVehicleType() == VehicleType.BUS) {
			requiredSpot = SpotType.LARGE;
		}

		for (ParkingSpot spot : parkingSpots) {

			if (spot.isAvailable() && spot.getSpotType() == requiredSpot) {
				return spot;
			}
		}

		return null;
	}

}
