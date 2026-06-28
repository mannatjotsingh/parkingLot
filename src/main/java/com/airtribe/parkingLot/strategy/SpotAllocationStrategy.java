package com.airtribe.parkingLot.strategy;

import java.util.List;

import com.airtribe.parkingLot.entity.ParkingSpot;
import com.airtribe.parkingLot.entity.Vehicle;


public interface SpotAllocationStrategy {

    ParkingSpot allocateSpot(Vehicle vehicle, List<ParkingSpot> parkingSpots);

}