package com.airtribe.parkingLot.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParkingSpot {

	private int spotId;
	private SpotType spotType;
	private boolean available;

}
