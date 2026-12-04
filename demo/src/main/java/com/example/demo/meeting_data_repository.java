package com.example.demo;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class meeting_data_repository {

    private static final int INTERVAL_MINUTES = 15;

    public record WeeklySlot(DayOfWeek day, LocalTime start, LocalTime end) {}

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
    //getter for sitecontext
    public site_context getSiteContext() {
        return sc;
    }
//getter for test sitecontext
    public site_context getTestSiteContext(site_context sc) {

        this.sc = sc;
        return sc;
    }


    /**
     * Gets users from meeting id
     * @param meeting_id
     * @return
     */
    ArrayList<user> GetUsersFromMeeting(int meeting_id) {

        return sc.GetUsersFromMeetingId(meeting_id);

    }
    /**
     * Returns meeting from meetid
     * @param meet_id
     * @return
     */
    meeting GetMeetingFromMeetId(int meet_id) {

        return sc.GetMeeting(meet_id);
    }
    /**
     * Gets admin user from meetingid
     * @param meet_id
     * @return
     */
    admin_user GetAdminUserFromMeetingId(int meet_id) {

        return sc.GetAdminUserFromMeetingId(meet_id);
    }
    /**
     * Get availabiltiy array list from userid
     * @param user_id
     * @return
     */
    ArrayList<availability> GetAvailabilityFromUserId(int user_id) {

        return sc.GetAvailabilityFromUserId(user_id);
    }

    /**
     * Finds unbooked 15-minute slots when every participant is available in a
     * typical week.
     *
     * @param meet_id the meeting to check
     * @return available slots from Monday through Sunday, ordered by start time
     * within each day
     */
    ArrayList<WeeklySlot> GetAvailableTimes(int meet_id) {
        ArrayList<WeeklySlot> times = new ArrayList<>();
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
        for (DayOfWeek day : DayOfWeek.values()) {
            String weekday = day.name();
            for (int minute = 0; minute < 24 * 60; minute += INTERVAL_MINUTES) {
                LocalTime start = LocalTime.MIDNIGHT.plusMinutes(minute);
                LocalTime end = start.plusMinutes(INTERVAL_MINUTES);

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
                    times.add(new WeeklySlot(day, start, end));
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



    /**
     * creates a booking, returns it id, or 0 for failure 
     * @param book
     * @return
     */
    int CreateBooking(booking book) {

        return sc.CreateBooking(book);

    }
/**
 * 
 * 
 * creates a meeting, returns its id or 0 for failure
 * @param meeting_name
 * @param meeting_description
 * @param admin_user_id
 * @return
 */
    int CreateMeeting(String meeting_name, String meeting_description, int admin_user_id) {

        return sc.CreateMeeting(new meeting(sc.GetNewMeetingId(), admin_user_id, meeting_name, meeting_description));

    }
/**
 * creates a admin user, returns its id or 0 for failure
 * @param user_name
 * @param password
 * @return
 */
    int CreateAdminUser(String user_name, String password) {

        return sc.CreateAdminUser(user_name, password);
    }


    /* 
    int CreateScheduler(int meeting_id){

        return sc.CreateScheduler( meeting_id);
    }
     */


    /**
     * creates a availability, returns its id or 0 for failure
     * @param availability
     * @return
     */
    int CreateAvailability(availability availability) {
        return sc.CreateAvailability(availability);
    }

    /**
     * creates a user, returns its id or 0 for failure
     * @param u
     * @return
     */
    int CreateUser(user u) {
        return sc.CreateUser(u);

    }
    /**
     * old function unused
     * @param au
     * @return
     */
    int ValidateAdminUser(admin_user au) {

        return sc.ValidateAdminUser(au);
    }
    /**
     * returns an array list of all the meetings
     * @return
     */
    ArrayList<meeting> GetMeetings() {

        return sc.GetMeetings();
    }
/**
 * 
 * removes a user from their id
 * @param user_id
 * @return
 */
    int KickUser(int user_id) {

        return sc.DeleteUser(user_id);

    }
/**
 * returns an array list of all the user
 * @return
 */
    ArrayList<user> GetUsers() {
        return sc.GetUsers();
    }
/**
 * returns an array list of all the availabiliy
 * @return
 */
    ArrayList<availability> GetAvailability() {

        return sc.GetAvailability();
    }
/**
 * returns an array list of all the bookings
 * @return
 */
    ArrayList<booking> GetBookings() {

        return sc.GetBookings();
    }
    /**
     * removes an availabilty from their id
     * @param ava_id
     * @return
     */
    int DeleteAvailability(int ava_id) {

        return sc.DeleteAvailability(ava_id);

    }
}
