package com.job.A1_MapStruct.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Car {

	private String model;
	private int noOfSeats;
	private CarType carType;
}
