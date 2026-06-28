package com.airtribe.parkingLot.strategy;

import com.airtribe.parkingLot.entity.Vehicle;

public interface FeeStrategy {
	double calculateFee(Vehicle vehicle, long hours);
}
