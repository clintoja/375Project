package com.example.demo;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class meeting_data_repository {

    private static final int SLOT_MINUTES = 30;
    private static final int DAYS_TO_SEARCH = 7;

    site_context sc;

    meeting_data_repository() {
        this(new site_context());
    }


 
    
    // Tests pass a site_context backed by a temporary SQLite database.
    meeting_data_repository(site_context sc) {
        this.sc = sc;
    }
    public void setSiteContext(site_context sc) {
        this.sc = sc;
    }

    public site_context getSiteContext() {
        return sc;
    }

    public site_context getTestSiteContext(site_context sc) {

        this.sc = sc;
        return sc;
    }

    ArrayList<user> GetUsersFromMeeting(int meeting_id) {

        return sc.GetUsersFromMeetingId(meeting_id);

    }

    meeting GetMeetingFromMeetId(int meet_id) {

        return sc.GetMeeting(meet_id);
    }

    admin_user GetAdminUserFromMeetingId(int meet_id) {

        return sc.GetAdminUserFromMeetingId(meet_id);
    }

    ArrayList<availability> GetAvailabilityFromUserId(int user_id) {

        return sc.GetAvailabilityFromUserId(user_id);
    }

    /**
     * Finds upcoming half-hour slots when every participant is available.
     * Weekday entries are applied once within the seven-day search window.
     *
     * @param meet_id the meeting to check
     * @return available slot start times in chronological order
     */
    ArrayList<LocalDateTime> GetAvailableTimes(int meet_id) {
        ArrayList<LocalDateTime> times = new ArrayList<>();
        List<user> participants = GetUsersFromMeeting(meet_id);
        if (participants.isEmpty()) {
            return times;
        }

        List<List<availability>> schedules = new ArrayList<>();
        for (user participant : participants) {
            List<availability> schedule = GetAvailabilityFromUserId(participant.GetUserId());
            if (schedule.isEmpty()) {
                return times;
            }
            schedules.add(schedule);
        }

        List<booking> bookings = GetBookingFromMeeting(meet_id);
        LocalDateTime now = LocalDateTime.now();
        LocalDate today = now.toLocalDate();
        for (int day = 0; day < DAYS_TO_SEARCH; day++) {
            LocalDate date = today.plusDays(day);
            String weekday = date.getDayOfWeek().name();
            for (int minute = 0; minute < 24 * 60; minute += SLOT_MINUTES) {
                LocalTime start = LocalTime.MIDNIGHT.plusMinutes(minute);
                LocalTime end = start.plusMinutes(SLOT_MINUTES);
                LocalDateTime candidate = date.atTime(start);
                if (candidate.isBefore(now)) {
                    continue;
                }

                // A midnight end belongs to the following day. The stored windows
                // use same-day start and end times.
                if (end.equals(LocalTime.MIDNIGHT)) {
                    continue;
                }

                boolean everyoneAvailable = schedules.stream().allMatch(schedule
                        -> schedule.stream().anyMatch(entry
                                -> weekday.equalsIgnoreCase(entry.GetWeekDay())
                                && entry.GetStartTime() != null && entry.GetEndTime() != null
                                && !start.isBefore(entry.GetStartTime())
                                && !end.isAfter(entry.GetEndTime())));
                boolean alreadyBooked = bookings.stream().anyMatch(book
                        -> weekday.equalsIgnoreCase(book.GetWeekDay())
                        && book.GetStartTime() != null && book.GetEndTime() != null
                        && start.isBefore(book.GetEndTime()) && end.isAfter(book.GetStartTime()));
                if (everyoneAvailable && !alreadyBooked) {
                    times.add(candidate);
                }
            }
        }
        return times;
    }

    ArrayList<booking> GetBookingFromMeeting(int meeting_id) {

        return sc.GetBookingFromMeeting(meeting_id);
    }

    /* 
    ArrayList<scheduler> GetSchedulerFromMeeting(int meeting_id){

        return  sc.GetSchedulerFromMeeting( meeting_id);
    }
     */
    //scheduler GetLatestScheduler(int meeting_id){
    //    return  sc.GetSchedulerFromMeeting( meeting_id).stream().max(Comparator.comparing(scheduler::GetStartTime)).orElse(null);
    //}

    //create functions are limited and will need work depending on how we do front end
    int CreateBooking(booking book) {

        return sc.CreateBooking(book);

    }

    int CreateMeeting(String meeting_name, String meeting_description, int admin_user_id) {

        return sc.CreateMeeting(new meeting(sc.GetNewMeetingId(), admin_user_id, meeting_name, meeting_description));

    }

    int CreateAdminUser(String user_name, String password) {

        return sc.CreateAdminUser(user_name, password);
    }


    /* 
    int CreateScheduler(int meeting_id){

        return sc.CreateScheduler( meeting_id);
    }
     */
    int CreateAvailability(availability availability) {
        return sc.CreateAvailability(availability);
    }

    int CreateUser(user u) {
        return sc.CreateUser(u);

    }

    int ValidateAdminUser(admin_user au) {

        return sc.ValidateAdminUser(au);
    }

    ArrayList<meeting> GetMeetings() {

        return sc.GetMeetings();
    }

    int KickUser(int user_id) {

        return sc.DeleteUser(user_id);

    }

    ArrayList<user> GetUsers() {
        return sc.GetUsers();
    }

    ArrayList<availability> GetAvailability() {

        return sc.GetAvailability();
    }

    ArrayList<booking> GetBookings() {

        return sc.GetBookings();
    }

    int DeleteAvailability(int user_id) {

        return sc.DeleteAvailability(user_id);

    }
}
