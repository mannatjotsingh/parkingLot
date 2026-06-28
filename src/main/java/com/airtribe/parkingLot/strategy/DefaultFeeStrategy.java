package com.airtribe.parkingLot.strategy;

import com.airtribe.parkingLot.entity.Vehicle;
import com.airtribe.parkingLot.entity.VehicleType;

public class DefaultFeeStrategy implements FeeStrategy {

	@Override
	public double calculateFee(Vehicle vehicle, long hours) {
		double rate = 0;

		if (vehicle.getVehicleType() == VehicleType.MOTORCYCLE) {
			rate = 10;
		} else if (vehicle.getVehicleType() == VehicleType.CAR) {
			rate = 20;
		} else if (vehicle.getVehicleType() == VehicleType.BUS) {
			rate = 50;
		}

		return rate * hours;
	}

}
