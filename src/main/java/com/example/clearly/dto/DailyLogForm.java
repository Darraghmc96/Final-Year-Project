package com.example.clearly.dto;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class DailyLogForm {
	
	@NotNull(message = "Please choose a date")
   
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate logDate;

    @Min(value = 0, message = "Itch must be between 0 and 10")
    @Max(value = 10, message = "Itch must be between 0 and 10")
    private int itchScore;

    @Min(value = 0, message = "Severity must be between 0 and 10")
    @Max(value = 10, message = "Severity must be between 0 and 10")
    private int severityScore;

    public LocalDate getLogDate() { return logDate; }
    public void setLogDate(LocalDate logDate) { this.logDate = logDate; }

    public int getItchScore() { return itchScore; }
    public void setItchScore(int itchScore) { this.itchScore = itchScore; }

    public int getSeverityScore() { return severityScore; }
    public void setSeverityScore(int severityScore) { this.severityScore = severityScore; }

}
