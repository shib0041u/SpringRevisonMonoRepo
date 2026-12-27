package com.job.A1_MapStruct.controller;

import java.io.IOException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.job.A1_MapStruct.customExceptions.ResourceNotAvailable;
import com.job.A1_MapStruct.dto.ValueRequestDTO;

@RestController
public class ExceptionTestController {
	@PostMapping("/checkresourceavailability")
	public ResponseEntity<String> raiseResourceNotAvailableException(@RequestBody ValueRequestDTO value) {
		if(value.value()==0) {
			throw new ResourceNotAvailable("Test call, no worries");
		}
		return ResponseEntity.ok().build();		//nobody
	}
	@PostMapping("/checkgenricexception")
	public ResponseEntity<String> raiseGenricException(@RequestBody ValueRequestDTO request) throws IOException{
		if(request.value()==0) {
			throw new IOException("Test call, no worries");
		}
		return ResponseEntity.ok().build();		//nobody
	}

}
