package org.example.test.adapater.controller;

import java.util.List;

public class ParkingSessionRepository {
    final List<ParkingSession> parkingSessions;

    public ParkingSessionRepository(List<ParkingSession> parkingSessions) {
        this.parkingSessions = parkingSessions;
    }

    ParkingSession find(String plateNumber) {
        return parkingSessions.stream()
                .filter(parkingSession -> parkingSession.getPlateNumber().equals(plateNumber))
                .findFirst().orElse(null);
    }

    void save(ParkingSession parkingSession) {
        parkingSessions.add(parkingSession);
    }
}