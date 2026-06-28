package com.airtribe.parkingLot.entity;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParkingFloor {
	private int floorNumber;
	private List<ParkingSpot> parkingSpots;
}
