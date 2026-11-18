package com.example.clearly.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.example.clearly.dto.DailyLogForm;
import com.example.clearly.model.DailyLog;
import com.example.clearly.model.User;
import com.example.clearly.repository.DailyLogRepository;
import com.example.clearly.repository.UserRepository;

@Service
public class DailyLogService {
	
	private final DailyLogRepository dailyLogRepository;
	private final UserRepository userRepository;
	
	public DailyLogService(DailyLogRepository dailyLogRepository, UserRepository userRepository) {
        this.dailyLogRepository = dailyLogRepository;
        this.userRepository = userRepository;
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
        });
        return form;
	}
	
	//updates the log that day if it exisrs
	public DailyLog save (DailyLogForm form , User user)
	{
		DailyLog log = dailyLogRepository.findByUserAndLogDate(user, form.getLogDate())
		.orElse(new DailyLog());
		
	    log.setUser(user);
        log.setLogDate(form.getLogDate());
        log.setItchScore(form.getItchScore());
        log.setSeverityScore(form.getSeverityScore());

        return dailyLogRepository.save(log);
	}
	
	
	
	

}
