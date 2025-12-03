package com.gwyne.StudentEval.utils;

import java.time.Year;

public interface IdGenerator {
    public default String generateId() {
        int year = Year.now().getValue(); // 4 digits
        int random = (int) (Math.random() * 1000); // 000–999
        long millis = System.currentTimeMillis() % 1000; // last 3 digits of time

        String uniquePart = String.format("%03d%03d", random, millis);

        return year + uniquePart;
    }
}
