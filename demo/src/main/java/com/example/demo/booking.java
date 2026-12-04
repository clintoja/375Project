package com.example.demo;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The class for storing a booking of a meeting
 * booking
 */
public class booking {
    
    private int booking_id;
    private int meeting_id; 
    private LocalTime startTime;
    private LocalTime endTime;
    private String weekDay;
    //constructors
    booking() {}

    booking(int booking_id, int meeting_id, String weekDay, LocalTime starTime, LocalTime endTime){

        this.booking_id = booking_id;
        this.meeting_id = meeting_id;
        this.startTime = starTime;
        this.endTime = endTime;
        this.weekDay = weekDay;
    }

    //getters and setter
    public int GetBookingId() { return booking_id; }
    public int GetMeetingId() { return meeting_id; }
    public LocalTime GetStartTime() { return startTime; }
    public LocalTime GetEndTime() { return endTime; }
    public String GetWeekDay() { return weekDay; }

    public void setMeetingId(int meeting_id) { this.meeting_id = meeting_id; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }
    public void setEndTime(LocalTime endTime) { this.endTime =  endTime; }
        public void setWeekDay(String weekDay) { this.weekDay =  weekDay; }

}
