package com.airtribe.parkingLot.entity;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParkingTicket {
	private int ticketId;
	private Vehicle vehicle;
	private ParkingSpot parkingSpot;
	private LocalDateTime entryTime;
	private LocalDateTime exitTime;
	private double fee;
	
	 public ParkingTicket(int ticketId, Vehicle vehicle,
             ParkingSpot parkingSpot,
             LocalDateTime entryTime) {

this.ticketId = ticketId;
this.vehicle = vehicle;
this.parkingSpot = parkingSpot;
this.entryTime = entryTime;
}

}
