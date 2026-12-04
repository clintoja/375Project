package com.example.demo;

import java.nio.file.Path;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.example.demo.meeting_data_repository.WeeklySlot;

public class MeetingDataRepositoryTests {
    @TempDir
    Path tempDir;

    private meeting_data_repository repository;
    private int meetingId;

    @BeforeEach
    void setUp() {
        site_context context = new site_context("jdbc:sqlite:" + tempDir.resolve("schedule.db"));
        repository = new meeting_data_repository(context);
        int adminId = repository.CreateAdminUser("admin", "test password");
        assertTrue(adminId > 0);
        meetingId = repository.CreateMeeting("Group meeting", "Test availability", adminId);
        assertTrue(meetingId > 0);

        int firstUser = repository.CreateUser(new user(0, meetingId, "James"));
        int secondUser = repository.CreateUser(new user(0, meetingId, "Jaydon"));

        assertTrue(firstUser > 0);
        assertTrue(secondUser > 0);

        for (DayOfWeek day : List.of(DayOfWeek.THURSDAY, DayOfWeek.MONDAY)) {
            assertTrue(repository.CreateAvailability(new availability(0, firstUser,
                    LocalTime.of(9, 0), LocalTime.of(11, 0), day.name(), 1)) > 0);
            assertTrue(repository.CreateAvailability(new availability(0, secondUser,
                    LocalTime.of(9, 15), LocalTime.of(9, 45), day.name(), 1)) > 0);
        }
    }

    @Test
    void getAvailableTimes() {
        assertEquals(List.of(
                new WeeklySlot(DayOfWeek.MONDAY, LocalTime.of(9, 15), LocalTime.of(9, 30)),
                new WeeklySlot(DayOfWeek.MONDAY, LocalTime.of(9, 30), LocalTime.of(9, 45)),
                new WeeklySlot(DayOfWeek.THURSDAY, LocalTime.of(9, 15), LocalTime.of(9, 30)),
                new WeeklySlot(DayOfWeek.THURSDAY, LocalTime.of(9, 30), LocalTime.of(9, 45))),
                repository.GetAvailableTimes(meetingId));
    }

    @Test
    void getAvailableTimesWithBooking() {
        int bookingId = repository.CreateBooking(new booking(0, meetingId,
                DayOfWeek.THURSDAY.name(), LocalTime.of(9, 30), LocalTime.of(9, 45)));
        assertTrue(bookingId > 0);

        assertEquals(List.of(
                new WeeklySlot(DayOfWeek.MONDAY, LocalTime.of(9, 15), LocalTime.of(9, 30)),
                new WeeklySlot(DayOfWeek.MONDAY, LocalTime.of(9, 30), LocalTime.of(9, 45)),
                new WeeklySlot(DayOfWeek.THURSDAY, LocalTime.of(9, 15), LocalTime.of(9, 30))),
                repository.GetAvailableTimes(meetingId));
    }

    @Test
    void getAvailableTimesWithMissingAvailability() {
        int userId = repository.CreateUser(new user(0, meetingId, "Peyton"));
        assertTrue(userId > 0);

        assertTrue(repository.GetAvailableTimes(meetingId).isEmpty());
    }
}
