package com.job.A1_MapStruct.mapper;

import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.job.A1_MapStruct.entity.Car;
import com.job.A1_MapStruct.entity.CarDTO;

@Mapper(componentModel = "spring")
public interface CarMapper {

	CarMapper INSTANCE = Mappers.getMapper(CarMapper.class);
	@Mapping(source = "noOfSeats",target = "seatCount")
	@Mapping(source = "carType",target = "type")
	CarDTO carToCarDTO(Car car);
	
	
//	@Mapping(source = "seatCount",target = "noOfSeats")
//	@Mapping(source = "type",target = "carType")
//	Car CarDtoToCar(CarDTO carDto);
	@InheritInverseConfiguration(name = "carToCarDTO")
	Car CarDtoToCar(CarDTO carDto);
}
