package org.example.test.adapater.controller;

public class GetParkingFeeController {


    private final ParkingFeeService parkingFeeService;

    public GetParkingFeeController(ParkingFeeService parkingFeeService) {
        this.parkingFeeService = parkingFeeService;
    }

    public int calculateFee(String plateNumber) {
        return parkingFeeService.calculate(plateNumber);
    }

}
