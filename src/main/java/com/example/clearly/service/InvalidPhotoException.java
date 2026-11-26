package com.example.clearly.service;

import org.springframework.stereotype.Service;

@Service
public class InvalidPhotoException extends RuntimeException {
	
	public InvalidPhotoException(String message)
	{
		super(message);
	}

}
