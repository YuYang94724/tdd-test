package org.example.test.adapater.controller;

import org.assertj.core.api.AbstractIntegerAssert;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;

class GetParkingFeeControllerTest {

    private GetParkingFeeController controller;
    private ParkingSessionRepository parkingSessionRepository;
    private ParkingFeeService parkingFeeService;

    @BeforeEach
    void setUp() {
        parkingSessionRepository = new ParkingSessionRepository(new ArrayList<>());
        parkingFeeService = new ParkingFeeService(parkingSessionRepository);
        controller = new GetParkingFeeController(parkingFeeService);
    }

    @Test
    void _2_cars() {

        when_drive_in(LocalDateTime.parse("2022-01-01T00:00:00"), "SSS-111");

        when_drive_in(LocalDateTime.parse("2022-01-01T00:00:00"), "SSS-222");

        when_drive_out(LocalDateTime.parse("2022-01-01T01:00:00"), "SSS-222");

        then_parking_fee("SSS-111").isEqualTo(0);
        then_parking_fee("SSS-222").isEqualTo(60);
    }

    private AbstractIntegerAssert<?> then_parking_fee(String plateNumber) {
        return Assertions.assertThat(controller.calculateFee(plateNumber));
    }

    private void when_drive_out(LocalDateTime endTime, String plateNumber) {
        ParkingSession parkingSession = parkingSessionRepository.find(plateNumber);
        parkingSession.driveOut(endTime);
        parkingSessionRepository.save(parkingSession);
    }

    private void when_drive_in(LocalDateTime startTime, String plateNumber) {
        ParkingSession parkingSession = ParkingSession.driveIn(
                startTime,
                plateNumber
        );
        parkingSessionRepository.save(parkingSession);
    }

    @Test
    void _1_hour_30_secs() {

        ParkingSession parkingSession = ParkingSession.driveIn(LocalDateTime.parse("2022-01-01T00:00:00"), "");
        parkingSession.driveOut(LocalDateTime.parse("2022-01-01T01:00:30"));

        parkingSessionRepository.save(parkingSession);
        int actual = controller.calculateFee("");

        Assertions.assertThat(actual).isEqualTo(120);
    }

    @Test
    void _1_hour() {

        ParkingSession parkingSession = ParkingSession.driveIn(LocalDateTime.parse("2022-01-01T00:00:00"), "");
        parkingSession.driveOut(LocalDateTime.parse("2022-01-01T01:00:00"));

        parkingSessionRepository.save(parkingSession);
        int actual = controller.calculateFee("");

        Assertions.assertThat(actual).isEqualTo(60);
    }

    @Test
    void _15_minutes_30_secs() {

        ParkingSession parkingSession = ParkingSession.driveIn(LocalDateTime.parse("2022-01-01T00:00:00"), "");
        parkingSession.driveOut(LocalDateTime.parse("2022-01-01T00:15:30"));

        parkingSessionRepository.save(parkingSession);
        int actual = controller.calculateFee("");

        Assertions.assertThat(actual).isEqualTo(60);
    }

    @Test
    void _15_minutes() {

        ParkingSession parkingSession = ParkingSession.driveIn(LocalDateTime.parse("2022-01-01T00:00:00"), "");
        parkingSession.driveOut(LocalDateTime.parse("2022-01-01T00:15:00"));

        parkingSessionRepository.save(parkingSession);
        int actual = controller.calculateFee("");

        Assertions.assertThat(actual).isEqualTo(0);
    }
}