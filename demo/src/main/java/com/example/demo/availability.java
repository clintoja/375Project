package com.example.demo;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.util.TimeZone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The main class for storing a user's availability
 * availability
 */
public class availability {
    private int availability_id;
    private int user_id;
    private LocalTime startTime;
    private LocalTime endTime;
    private String weekDay;
    private int repeating; 
    private TimeZone timeZone;
    //constructors
    availability(){}
    availability(int availability_id, int user_id, LocalTime startTime, LocalTime endTime, String weekDay, int repeating){

        this.availability_id = availability_id;
        this.user_id = user_id;
        this.startTime = startTime;
        this.endTime = endTime;
        this.weekDay  = weekDay;
        this.repeating = repeating;


    }
    //getters and setters
    public int GetAvailabilityId() { return availability_id; }
    public int GetUserId() { return user_id; }
    public LocalTime GetStartTime() { return startTime; }
    public LocalTime GetEndTime() { return endTime; }
    public String GetWeekDay() { return weekDay; }
    public int GetRepeating() { return repeating; }




    public void setUserId(int user_id ) { this.user_id = user_id; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }
    public void setWeekDay( String weekDay) { this.weekDay = weekDay; }
    public void setRepeating(int repeating) { this.repeating = repeating; }
}
