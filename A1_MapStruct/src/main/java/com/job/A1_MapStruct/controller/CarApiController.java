package com.job.A1_MapStruct.controller;

import org.springframework.stereotype.Component;

import com.job.A1_MapStruct.entity.Car;
import com.job.A1_MapStruct.entity.CarDTO;
import com.job.A1_MapStruct.entity.CarType;
import com.job.A1_MapStruct.mapper.CarMapper;


@Component
public class CarApiController {
	 private final CarMapper carMapper;

    public CarApiController(CarMapper carMapper) {
        this.carMapper = carMapper;
    }
	public void method1() {
		Car car = new Car("Honda City", 5, CarType.SEDAN);
        CarDTO carDTO = carMapper.carToCarDTO(car);
        System.out.println("CarDTO: " + carDTO);
        
        CarDTO dtoInput = new CarDTO("Toyota Fortuner", 7, "SUV");
        Car carOutput = carMapper.CarDtoToCar(dtoInput);
        System.out.println("Car: " + carOutput);
	}
}
