package com.example.clearly.controller;

import org.springframework.stereotype.Controller;

import com.example.clearly.service.DailyLogService;
import com.example.clearly.service.PhotoStorageService;

@Controller
public class PhotoController {
	
	 private final DailyLogService dailyLogService;
	    private final PhotoStorageService photoStorageService;

	    public PhotoController(DailyLogService dailyLogService, PhotoStorageService photoStorageService) {
	        this.dailyLogService = dailyLogService;
	        this.photoStorageService = photoStorageService;
	    }
	    
	    //sends the image to the owner 

}
