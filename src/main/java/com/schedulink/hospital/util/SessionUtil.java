package com.schedulink.hospital.util;

import java.util.UUID;

public class SessionUtil {

    public static String generateSessionId() {
        return UUID.randomUUID().toString();
    }
}