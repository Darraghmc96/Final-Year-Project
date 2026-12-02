package com.example.clearly.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.clearly.dto.DailyLogForm;
import com.example.clearly.model.DailyLog;
import com.example.clearly.model.Photo;
import com.example.clearly.model.User;
import com.example.clearly.repository.DailyLogRepository;
import com.example.clearly.repository.PhotoRepository;
import com.example.clearly.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class DailyLogService {
	
	private final DailyLogRepository dailyLogRepository;
	private final UserRepository userRepository;
	private final PhotoRepository photoRepository;
	private final PhotoStorageService photoStorageService;
	
	public DailyLogService(DailyLogRepository dailyLogRepository, UserRepository userRepository,
            PhotoRepository photoRepository, PhotoStorageService photoStorageService) {
            this.dailyLogRepository = dailyLogRepository;
            this.userRepository = userRepository;
            this.photoRepository = photoRepository;
            this.photoStorageService = photoStorageService;
}
	
	//get logged in user by their name 
	public User getUser(String username ) {
		return userRepository.findByUsername(username)
				.orElseThrow(() -> new IllegalStateException("Logged-in user not found"));
	}
	
	//the form for the date.
	//fills in data if day is logged already
	public DailyLogForm getFormFor(User user, LocalDate date)
	{
		DailyLogForm form = new DailyLogForm();
		form.setLogDate(date);
		
		dailyLogRepository.findByUserAndLogDate(user,date).ifPresent(log -> {
            form.setItchScore(log.getItchScore());
            form.setSeverityScore(log.getSeverityScore());
            //splits the text at each comma 
            if (log.getAffectedAreas() != null) {
                form.setAffectedAreas(new ArrayList<>(Arrays.asList(log.getAffectedAreas().split(","))));
            }
            form.setSleepHours(log.getSleepHours());
            form.setStressLevel(log.getStressLevel());
            form.setDiet(log.getDiet());
            form.setProductsUsed(log.getProductsUsed());
            form.setNotes(log.getNotes());
            
            
            
        });
        return form;
	}
	
	//updates the log that day if it exisrs
	@Transactional // makes all database steps happen at once or not at all
	public DailyLog save (DailyLogForm form , User user , MultipartFile photo)
	{
		DailyLog log = dailyLogRepository.findByUserAndLogDate(user, form.getLogDate())
		.orElse(new DailyLog());
		
	    log.setUser(user);
        log.setLogDate(form.getLogDate());
        log.setItchScore(form.getItchScore());
        log.setSeverityScore(form.getSeverityScore());
        log.setAffectedAreas(String.join(",", form.getAffectedAreas()));
        log.setSleepHours(form.getSleepHours());
        log.setStressLevel(form.getStressLevel());
        log.setDiet(form.getDiet());
        log.setProductsUsed(form.getProductsUsed());
        log.setNotes(form.getNotes());
        
        
        //LEFT OF HERE 
        if (photo !=null &&  !photo.isEmpty() )
        {
        	String storedName = photoStorageService.Store(photo);
        	 log.addPhoto(new Photo(storedName, photo.getContentType()));
        }

        return dailyLogRepository.save(log);
	}
	
	//optional - either has something or it doesnt 
	public Optional <DailyLog> findByDate(User user , LocalDate date)
	{
		return dailyLogRepository.findByUserAndLogDate(user, date);
	}
	
	
	
	

}
