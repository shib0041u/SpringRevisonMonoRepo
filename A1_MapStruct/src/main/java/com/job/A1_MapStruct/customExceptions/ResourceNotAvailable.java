package com.job.A1_MapStruct.customExceptions;

public class ResourceNotAvailable extends RuntimeException {

	public ResourceNotAvailable(String message) {
		super(message);
	}
}
