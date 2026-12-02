package com.example.demo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;

public class meeting_data_repository {

    site_context sc;

    meeting_data_repository(){
         sc = new site_context();

    }


    public site_context getSiteContext() {return sc;}


    ArrayList<user> GetUsersFromMeeting(int meeting_id){



        return  sc.GetUsersFromMeetingId(meeting_id);

    }



    meeting GetMeetingFromMeetId(int meet_id){


        return sc.GetMeeting(meet_id);
    }



    admin_user GetAdminUserFromMeetingId(int meet_id){



        return sc.GetAdminUserFromMeetingId(meet_id);
    }

    ArrayList<availability> GetAvailabilityFromUserId(int user_id){



        return sc.GetAvailabilityFromUserId(user_id);
    }


    //fill this out
    ArrayList<LocalDateTime> GetAvailableTimes(int meet_id){


        return  null;
    }

    ArrayList<booking> GetBookingFromMeeting(int meeting_id){

        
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
    int CreateBooking(booking book){

        return sc.CreateBooking(book);

    }

    int CreateMeeting(String meeting_name, String meeting_description, int admin_user_id){


        return  sc.CreateMeeting(new meeting(sc.GetNewMeetingId(), admin_user_id, meeting_name, meeting_description ));

    }

    int CreateAdminUser(String user_name, String password){

        return  sc.CreateAdminUser(user_name,password );
    }


/* 
    int CreateScheduler(int meeting_id){

        return sc.CreateScheduler( meeting_id);
    }
        */
    int CreateAvailability(availability availability){
        return sc.CreateAvailability(availability);
    }
    int CreateUser(user u){
        return sc.CreateUser(u);

    }

    int ValidateAdminUser(admin_user au){

        return sc.ValidateAdminUser(au);
    }


    ArrayList<meeting> GetMeetings(){

        return sc.GetMeetings();
    }

    int KickUser(int user_id){



         return sc.DeleteUser(user_id);

        
    }
    ArrayList<user> GetUsers(){
        return sc.GetUsers();
    }
    ArrayList<availability> GetAvailability(){


        return sc.GetAvailability();
    }
        ArrayList<booking> GetBookings(){


        return sc.GetBookings();
    }
    int DeleteAvailability(int user_id){



         return sc.DeleteAvailability(user_id);

        
    }
}
