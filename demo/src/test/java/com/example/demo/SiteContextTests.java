package com.example.demo;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class SiteContextTests {

    @Test
    @Disabled("Test pending")
    void addSampleData() {
    }

    @TempDir
    Path tempDir;

    site_context sc;

    @BeforeEach
    void Purge() {
        //create new database
        sc = new site_context("jdbc:sqlite:" + tempDir.resolve("schedule.db"));
        sc.AddSampleData();
    }
  
    @Test
    void getUsersFromMeetingId() {
        //assert it gets users from database from a meeting id, and matches the name
        assertEquals(sc.GetUsers().stream().filter(m -> m.GetMeetingId() == 1).findFirst().orElse(null).GetUserName(), "james");
    }

    @Test

    void getAvailabilityFromUserId() {
        //assert it gets availability from database from a userid, and matches the day
        assertEquals(sc.GetAvailability().stream().filter(m -> m.GetUserId() == 1).findFirst().orElse(null).GetWeekDay(), "Tuesday");

    }

    @Test

    void getBookingFromMeeting() {
        //assert it gets booking from database from a meeting, and matches the time
        assertEquals(sc.GetBookings().stream().filter(m -> m.GetMeetingId() == 1).findFirst().orElse(null).GetStartTime().toString(), "00:00");

    }


    @Test

    void getMeeting() {
        //assert it gets the meeting from database, and matches the name
        assertEquals(sc.GetMeeting(1).GetMeetingName(), "my meeting");

    }

    @Test
    void getBooking() {
        //assert this gets bookings properly, by check size
        assertTrue(sc.GetBookings().size() >= 1);
        //checks a specific booking meeting id ==1
        assertTrue(sc.GetBookings().stream().filter(x -> x.GetBookingId() == 1).findFirst().orElse(null).GetMeetingId() == 1);

    }

    @Test
    void GetMeetings() {
        //assert this gets meetings properly, by check size
        assertTrue(sc.GetMeetings().size() >= 1);
        //checks a specific meetings admin id ==1
        assertTrue(sc.GetMeetings().stream().filter(x -> x.GetMeetingId() == 1).findFirst().orElse(null).GetAdminUserId() == 1);

    }

    @Test
    void GetUsers() {
        //assert this gets meetings properly, by check size
        assertTrue(sc.GetUsers().size() >= 1);
        //checks a specific users admin id ==1
        assertTrue(sc.GetUsers().stream().filter(x -> x.GetUserId() == 1).findFirst().orElse(null).GetMeetingId() == 1);
        //checks a specific users name == james
        assertTrue(sc.GetUsers().stream().filter(x -> x.GetUserId() == 1).findFirst().orElse(null).GetUserName().equals("james"));

    }

    @Test
    void GetAvailability() {
         //assert this gets meetings properly, by check size
        assertTrue(sc.GetAvailability().size() >= 1);
        //checks a specific availability user id ==1
        assertTrue(sc.GetAvailability().stream().filter(x -> x.GetAvailabilityId() == 1).findFirst().orElse(null).GetUserId() == 1);

    }

    //unused
    @Test
    @Disabled("Test pending")
    void validateAdminUser() {
    }

    @Test

    void getAdminUserFromMeetingId() {

        assertEquals(sc.GetAdminUserFromMeetingId(1).GetUserName(), "admin");
    }

    @Test
    void createAdminUser() {
        int adminId = sc.CreateAdminUser("new admin", "test password");

        assertTrue(adminId > 1);
        assertEquals(1, sc.ValidateAdminUser(adminId));
    }

    @Test
    void createBooking() {
        int bookingId = sc.CreateBooking(new booking(0, 1, "Friday",
                java.time.LocalTime.parse("10:00"), java.time.LocalTime.parse("11:00")));

        assertTrue(bookingId > 1);
        assertEquals("Friday", sc.GetBookingFromMeeting(1).get(1).GetWeekDay());
    }

    @Test
    void createUser() {
        int userId = sc.CreateUser(new user(0, 1, "new participant"));

        assertTrue(userId > 3);
        assertTrue(sc.GetUsersFromMeetingId(1).stream()
                .anyMatch(participant -> participant.GetUserId() == userId
                        && "new participant".equals(participant.GetUserName())));
    }

    @Test
    void createMeeting() {
        int meetingId = sc.CreateMeeting(new meeting(0, 1, "Project review", "Review progress"));

        assertTrue(meetingId > 1);
        assertEquals("Project review", sc.GetMeeting(meetingId).GetMeetingName());
    }

    @Test
    @Disabled("CreateScheduler is commented out")
    void createScheduler() {
    }

    @Test
    void createAvailability() {
        int availabilityId = sc.CreateAvailability(new availability(0, 1,
                java.time.LocalTime.parse("14:00"), java.time.LocalTime.parse("15:00"), "Friday", 0));

        assertTrue(availabilityId > 6);
        assertEquals("Friday", sc.GetAvailabilityFromUserId(1).get(2).GetWeekDay());
    }

    @Test
    void getNewMeetingId() {
        assertEquals(2, sc.GetNewMeetingId());
    }

    @Test 
    void DeleteAvailabilityTest(){
        sc.DeleteAvailability(1);
        assertEquals(null, sc.GetAvailability().stream().filter(x -> x.GetAvailabilityId() == 1).findFirst().orElse(null));
    }
        @Test 
    void DeleteUserTest(){
        sc.DeleteUser(1);
        assertEquals(null, sc.GetUsers().stream().filter(x -> x.GetUserId() == 1).findFirst().orElse(null));
    }
}
