package com.example.clearly.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;

@Entity
public class Photo {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	 @ManyToOne(fetch = FetchType.LAZY, optional = false)
	 @JoinColumn(name = "daily_log_id", nullable = false)
	private DailyLog dailyLog;
	 
	 @Column(nullable = false, unique = true, length = 100)
	 private String fileName;
	 
	 @Column(nullable = false, length = 50)
	 private String contentType;
	 
	 @Column(nullable = false, updatable = false)
	 private LocalDateTime uploadedAt;
	 
	 
	 
	 public Photo(){ 
	 }
	 
	 public Photo(String fileName, String contentType)
	 {
		 this.fileName = fileName;
		 this.contentType = contentType;
	 }
	 
	 // runs automatically just before the photo is first saved
	    @PrePersist
	 public void onCreate()
	 {
		 uploadedAt = LocalDateTime.now();
	 }
	 
	 public Long getId() { return id; }

	    public DailyLog getDailyLog() { return dailyLog; }
	    public void setDailyLog(DailyLog dailyLog) { this.dailyLog = dailyLog; }

	    public String getFileName() { return fileName; }

	    public String getContentType() { return contentType; }
	    
	    public LocalDateTime getUploadedAt() { return uploadedAt;}
	 
	 
	 
	 
	 
	 

}
