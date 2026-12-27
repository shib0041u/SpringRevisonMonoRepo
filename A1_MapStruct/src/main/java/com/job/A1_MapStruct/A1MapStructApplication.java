package com.job.A1_MapStruct;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.job.A1_MapStruct.controller.CarApiController;

@SpringBootApplication
public class A1MapStructApplication {

	public static void main(String[] args) {
		ApplicationContext context= SpringApplication.run(A1MapStructApplication.class, args);
		CarApiController controller = context.getBean(CarApiController.class);
		controller.method1();
	}

}
