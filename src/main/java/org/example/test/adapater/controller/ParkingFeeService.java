package org.example.test.adapater.controller;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class ParkingFeeService {
    final ParkingSessionRepository parkingSessionRepository;

    public ParkingFeeService(ParkingSessionRepository parkingSessionRepository) {
        this.parkingSessionRepository = parkingSessionRepository;
    }

    int calculate(String plateNumber) {
        ParkingSession parkingSession = parkingSessionRepository.find(plateNumber);

        LocalDateTime startTime = parkingSession.getStartTime();
        LocalDateTime endTime = parkingSession.getEndTime();
        if (startTime == null || endTime == null) { return 0;}
        Duration between = Duration.between(startTime, endTime);

        long ceilingMinutes = getCeilingMinutes(between);
        if (ceilingMinutes <= 15) {
            return 0;
        }

        int hours = (int) getCeilingHours(between);
        return 60 * hours;
    }

    static long getCeilingHours(Duration between) {
        return between.plus(1, ChronoUnit.HOURS)
                .minus(1, ChronoUnit.NANOS)
                .toHours();
    }

    static long getCeilingMinutes(Duration between) {
        return between
                .plus(1, ChronoUnit.MINUTES)
                .minus(1, ChronoUnit.NANOS)
                .toMinutes();
    }
}