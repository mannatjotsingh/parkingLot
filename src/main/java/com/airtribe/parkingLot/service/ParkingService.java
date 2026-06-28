package com.airtribe.parkingLot.service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.airtribe.parkingLot.entity.ParkingSpot;
import com.airtribe.parkingLot.entity.ParkingTicket;
import com.airtribe.parkingLot.entity.Vehicle;
import com.airtribe.parkingLot.strategy.FeeStrategy;
import com.airtribe.parkingLot.strategy.SpotAllocationStrategy;
import com.airtribe.parkingLot.util.IdGenerator;

public class ParkingService {

    private List<ParkingSpot> parkingSpots;
    private List<ParkingTicket> parkingTickets;

    private SpotAllocationStrategy allocationStrategy;
    private FeeStrategy feeStrategy;

    public ParkingService(List<ParkingSpot> parkingSpots,
                          SpotAllocationStrategy allocationStrategy,
                          FeeStrategy feeStrategy) {

        this.parkingSpots = parkingSpots;
        this.allocationStrategy = allocationStrategy;
        this.feeStrategy = feeStrategy;

        parkingTickets = new ArrayList<>();
    }

    /**
     * synchronized ensures two vehicles don't get
     * assigned the same parking spot simultaneously.
     */
    public synchronized ParkingTicket checkIn(Vehicle vehicle) {

        ParkingSpot spot =
                allocationStrategy.allocateSpot(vehicle, parkingSpots);

        if (spot == null) {

            System.out.println("No parking spot available.");

            return null;
        }

        spot.setAvailable(false);

        ParkingTicket ticket =
                new ParkingTicket(
                        IdGenerator.generateTicketId(),
                        vehicle,
                        spot,
                        LocalDateTime.now());

        parkingTickets.add(ticket);

        System.out.println("Vehicle Checked In Successfully");

        System.out.println(ticket);

        return ticket;
    }

    /**
     * synchronized ensures only one checkout updates
     * the parking spot and ticket at a time.
     */
    public synchronized void checkOut(int ticketId) {

        ParkingTicket ticket = null;

        for (ParkingTicket t : parkingTickets) {

            if (t.getTicketId() == ticketId) {

                ticket = t;
                break;
            }
        }

        if (ticket == null) {

            System.out.println("Invalid Ticket.");

            return;
        }

        if (ticket.getExitTime() != null) {

            System.out.println("Vehicle already checked out.");

            return;
        }

        ticket.setExitTime(LocalDateTime.now());

        long hours =
                Duration.between(
                        ticket.getEntryTime(),
                        ticket.getExitTime()).toHours();

        if (hours == 0) {
            hours = 1;
        }

        double fee =
                feeStrategy.calculateFee(
                        ticket.getVehicle(),
                        hours);

        ticket.setFee(fee);

        ticket.getParkingSpot().setAvailable(true);

        System.out.println("Vehicle Checked Out");

        System.out.println("Parking Fee = ₹" + fee);
    }

    public void showAvailableSpots() {

        System.out.println("\nAvailable Parking Spots");

        for (ParkingSpot spot : parkingSpots) {

            if (spot.isAvailable()) {

                System.out.println(spot);
            }
        }
    }

    public void showAllTickets() {

        System.out.println("\nParking Tickets");

        for (ParkingTicket ticket : parkingTickets) {

            System.out.println(ticket);
        }
    }

    public List<ParkingTicket> getParkingTickets() {
        return parkingTickets;
    }
}