package org.example.test.adapater.controller;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ParkingSession {

    private String plateNumber;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    static ParkingSession driveIn(LocalDateTime startTime, String plateNumber) {
        ParkingSession parkingSession = new ParkingSession();
        parkingSession.setStartTime(startTime);
        parkingSession.setPlateNumber(plateNumber);
        return parkingSession;
    }

    void driveOut(LocalDateTime endTime) {
        setEndTime(endTime);
    }
}
