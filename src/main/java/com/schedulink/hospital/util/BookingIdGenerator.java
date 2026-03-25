package com.schedulink.hospital.util;

import java.util.UUID;

public class BookingIdGenerator {

    private BookingIdGenerator() {
        
    }

    public static String generateBookingId() {
        return "HOS-BOOK-" + UUID.randomUUID().toString();
    }
}