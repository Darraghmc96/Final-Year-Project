package com.example.clearly.dto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class DailyLogForm {
	
	public static final List<String> Areas = List.of("Face", "Eyelids", "Neck", "Scalp", "Hands", "Wrists",
        "Inner elbows", "Arms", "Torso", "Behind knees", "Legs", "Feet" , "Ankles" , "Toes");
	
	@NotNull(message = "Please choose a date")
   
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate logDate;

    @Min(value = 0, message = "Itch must be between 0 and 10")
    @Max(value = 10, message = "Itch must be between 0 and 10")
    private int itchScore;

    @Min(value = 0, message = "Severity must be between 0 and 10")
    @Max(value = 10, message = "Severity must be between 0 and 10")
    private int severityScore;
    
    
    
    private List <String> affectedAreas = new ArrayList();
    
    @DecimalMin(value = "0.0" , message = "Sleep cant be negative")
    @DecimalMax(value = "24.0" , message = "Sleep cant be more than 24 hours" )
    private Double sleepHours;
    
    @Min(value = 1, message = "Stress must be between 1 and 5")
    @Max(value = 5, message = "Stress must be betweee  1 and 5")
    private int stressLevel;
    
    @Size(max = 500 , message = "Keep diet below 500 characters ")
    private String diet; 
    
    @Size(max = 500 , message = "Keep products used to below 500 chracters")
    private String productsUsed;
    
    @Size(max = 1000 , message = "Keep notes to under 1000 characters")
    private String notes;
    
    
    
    
    
    
    

    public LocalDate getLogDate() { return logDate; }
    public void setLogDate(LocalDate logDate) { this.logDate = logDate; }

    public int getItchScore() { return itchScore; }
    public void setItchScore(int itchScore) { this.itchScore = itchScore; }

    public int getSeverityScore() { return severityScore; }
    public void setSeverityScore(int severityScore) { this.severityScore = severityScore; }
    
    public List<String> getAffectedAreas() { return affectedAreas; }
    public void setAffectedAreas(List<String> affectedAreas) { this.affectedAreas = affectedAreas; }

    public Double getSleepHours() { return sleepHours; }
    public void setSleepHours(Double sleepHours) { this.sleepHours = sleepHours; }

    public Integer getStressLevel() { return stressLevel; }
    public void setStressLevel(Integer stressLevel) { this.stressLevel = stressLevel; }

    public String getDiet() { return diet; }
    public void setDiet(String diet) { this.diet = diet; }

    public String getProductsUsed() { return productsUsed; }
    public void setProductsUsed(String productsUsed) { this.productsUsed = productsUsed; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

}
