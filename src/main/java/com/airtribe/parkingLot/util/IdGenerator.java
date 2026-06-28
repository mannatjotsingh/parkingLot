package com.airtribe.parkingLot.util;

import java.util.concurrent.atomic.AtomicInteger;

public class IdGenerator {

    private static final AtomicInteger ticketCounter =
            new AtomicInteger(1000);

    private IdGenerator() {
    }

    public static int generateTicketId() {

        return ticketCounter.incrementAndGet();
    }
}