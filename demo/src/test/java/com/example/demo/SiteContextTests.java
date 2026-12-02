package com.example.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import org.springframework.security.crypto.password.Pbkdf2PasswordEncoder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class SiteContextTests {
    @Test
    @Disabled("Test pending")
    void addSampleData() {
    }

site_context sc;
    @BeforeEach 
    void Purge(){
         sc= new site_context();
        //sc.PurgeDB();
        //sc.AddSampleData();
    }
    @Test
    
    void getUsersFromMeetingId() {
        


        assertEquals(sc.GetUsers().stream().filter(m -> m.GetMeetingId() == 1).findFirst().orElse(null).GetUserName(), "james" );



    }

    @Test
    
    void getAvailabilityFromUserId() {

     assertEquals(sc.GetAvailability().stream().filter(m -> m.GetUserId() == 1).findFirst().orElse(null).GetWeekDay(), "Tuesday" );


    }

    @Test
    
    void getBookingFromMeeting() {

     assertEquals(sc.GetBookings().stream().filter(m -> m.GetMeetingId() ==1).findFirst().orElse(null).GetStartTime().toString(), "00:00" );

    }
/* 
    @Test
   
    void getSchedulerFromMeeting() {

                        site_context sc = new site_context();

        sc.AddSampleData();

        assertEquals(sc.GetSchedulerFromMeeting(1).get(0).GetStartTime().getDayOfMonth(), 1);
    }*/

    @Test
  
    void getMeeting() {



        assertEquals(sc.GetMeeting(1).GetMeetingName(),"my meeting"  );

    }

@Test
        void getBooking() {



        assertTrue(sc.GetBookings().size() >=1 );
        assertTrue(sc.GetBookings().stream().filter(x -> x.GetBookingId() == 1).findFirst().orElse(null).GetMeetingId() ==1);


    }

    @Test
        void GetMeetings() {



        assertTrue(sc.GetMeetings().size() >=1 );
        assertTrue(sc.GetMeetings().stream().filter(x -> x.GetMeetingId() == 1).findFirst().orElse(null).GetAdminUserId() ==1);


    }

      @Test
        void GetUsers() {



        assertTrue(sc.GetUsers().size() >=1 );
        assertTrue(sc.GetUsers().stream().filter(x -> x.GetUserId() == 1).findFirst().orElse(null).GetMeetingId() ==1);

        assertTrue(sc.GetUsers().stream().filter(x -> x.GetUserId() == 1).findFirst().orElse(null).GetUserName().equals("james"));

    }

         @Test
        void GetAvailability() {



        assertTrue(sc.GetAvailability().size() >=1 );
        assertTrue(sc.GetAvailability().stream().filter(x -> x.GetAvailabilityId() == 1).findFirst().orElse(null).GetUserId() ==1);


    }
    @Test
    @Disabled("Test pending")
    void validateAdminUser() {
    }

    @Test

    void getAdminUserFromMeetingId() {


        


        assertEquals(sc.GetAdminUserFromMeetingId(1).GetUserName(),"admin"  );
    }

    @Test
    @Disabled("Test pending")
    void createAdminUser() {
    }

    @Test
    @Disabled("Test pending")
    void createBooking() {
    }

    @Test
    @Disabled("Test pending")
    void createUser() {
    }

    @Test
    @Disabled("Test pending")
    void createMeeting() {
    }

    @Test
    @Disabled("Test pending")
    void createScheduler() {
    }

    @Test
    @Disabled("Test pending")
    void createAvailability() {
    }

    @Test
    @Disabled("NonUsed Function")
    void getNewMeetingId() {
    }
}
