package com.example.clearly.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "daily_logs")

public class DailyLog {
	     @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @ManyToOne(fetch = FetchType.LAZY, optional = false)
	    @JoinColumn(name = "user_id", nullable = false)
	    private User user;

	    @Column(name = "log_date", nullable = false)
	    private LocalDate logDate;

	    @Column(nullable = false)
	    private int itchScore;

	    @Column(nullable = false)
	    private int severityScore;
	    
	    @Column(length = 255)
	    private String affectedAreas;
	    
	    private Double sleepHours;
	    
	    private int stressLevel;
	    
	    @Column(length = 500)
	    private String diet;
	    
	    @Column(length = 500)
	    private String productsUsed;
	    
	    @Column(length = 1000)
	    private String notes;
	    
	    
	    @OneToMany(mappedBy = "dailyLog", cascade = CascadeType.ALL, orphanRemoval = true)
	    private List<Photo> photos = new ArrayList<>();


	    public DailyLog() {
	    }

	    public Long getId() { return id; }

	    public User getUser() { return user; }
	    public void setUser(User user) { this.user = user; }

	    public LocalDate getLogDate() { return logDate; }
	    public void setLogDate(LocalDate logDate) { this.logDate = logDate; }

	    public int getItchScore() { return itchScore; }
	    public void setItchScore(int itchScore) { this.itchScore = itchScore; }

	    public int getSeverityScore() { return severityScore; }
	    public void setSeverityScore(int severityScore) { this.severityScore = severityScore; }
	    
	    public String getAffectedAreas() {
	 			return affectedAreas;
	 		}

	 		public void setAffectedAreas(String affectedAreas) {
	 			this.affectedAreas = affectedAreas;
	 		}

	 		public Double getSleepHours() {
	 			return sleepHours;
	 		}

	 		public void setSleepHours(Double sleepHours) {
	 			this.sleepHours = sleepHours;
	 		}

	 		public int getStressLevel() {
	 			return stressLevel;
	 		}

	 		public void setStressLevel(int stressLevel) {
	 			this.stressLevel = stressLevel;
	 		}

	 		public String getDiet() {
	 			return diet;
	 		}

	 		public void setDiet(String diet) {
	 			this.diet = diet;
	 		}

	 		public String getProductsUsed() {
	 			return productsUsed;
	 		}

	 		public void setProductsUsed(String productsUsed) {
	 			this.productsUsed = productsUsed;
	 		}

	 		public String getNotes() {
	 			return notes;
	 		}

	 		public void setNotes(String notes) {
	 			this.notes = notes;
	 		}
	 		
	 		public List<Photo> getPhotos()
	 		{
	 			return photos;
	 		}
	 		
	 		public void addPhoto(Photo photo)
	 		{
	 			photo.setDailyLog(this);
	 			photos.add(photo);
	 		}
	}


