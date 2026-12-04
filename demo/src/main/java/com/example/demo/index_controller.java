package com.example.demo;

import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
 


/**
 * 
 * 
 * This controller is the class containing all of the controllers for our project
 */
@Controller 
public class index_controller {
    
//class member meeting data repository contains all of our means to store and retrieve data
meeting_data_repository mdr;

//basic controller
index_controller() {
    mdr = new meeting_data_repository();

}
//controller with meeting data repo
index_controller(meeting_data_repository mdr) {this.mdr = mdr;}

//getters and setters for controller
public meeting_data_repository getMdr() {return mdr;}
public void setMdr(meeting_data_repository mdr) {this.mdr = mdr;}





/**
 * 
 * basic mapping returns the create-meet.html view
 * 
 */
@GetMapping("/create-meet")
public String create_meet(Model model) {
    return "create-meet";

    
}
/**
 * 
 * basic mapping returns the index.html view
 * 
 */
@GetMapping("/")
public String index(Model model) {
    return "index";

    
}


/**
 * 
 * returns the view.html view, contains logic for validating meet_id
 * 
 */
@GetMapping("view-meet")
public String view_meet(@RequestParam String meet_id, Model model) {


        //if null or blank, return error view
        if (meet_id == null || meet_id.isBlank()){

            model.addAttribute("error", "No such meeting");
            return "error";
        }

        //if parsing int returns an excpetion or negative, reject and return error view
           try     {if (Integer.parseInt(meet_id) <= 0){

            model.addAttribute("error", "No such meeting");
            return "error";
        }} catch (NumberFormatException e){
                    model.addAttribute("error", "Incorrect meet_id format");
            return "error";
        }


        //if it returns a meeting from mdr, then process info
    if (mdr.GetMeetingFromMeetId(Integer.parseInt(meet_id) )!= null){

    //first get  models from mdr, all meeting info like meeting, users, availabilities, admin user
    meeting meet = mdr.GetMeetingFromMeetId(Integer.parseInt(meet_id));
    ArrayList<availability> availabilities = new ArrayList<>();
    ArrayList<user> users = mdr.GetUsersFromMeeting(Integer.parseInt(meet_id));
    admin_user au = mdr.GetAdminUserFromMeetingId(Integer.parseInt(meet_id));

    //System.out.print(meet.GetMeetingName());

    //for all users add their availabilities 
    for (user u: users){
        availabilities.addAll(mdr.GetAvailabilityFromUserId(u.GetUserId()));
    }
//add models to model, for rendering in view
      model.addAttribute("availableTimes", mdr.GetAvailableTimes(meet.GetMeetingId()));
    model.addAttribute("availabilities", availabilities);
    model.addAttribute("au", au) ;
    model.addAttribute("meet", meet);
    model.addAttribute("users", users);

    //add bookings as well
    ArrayList<booking> books = mdr.GetBookingFromMeeting(Integer.parseInt(meet_id));
    if (books.size() > 0){
        model.addAttribute("books", books);
    }
    } else {
        //if it is null, return error
                model.addAttribute("error", "No such meeting");
                return "error";

    }
    return "view-meet";

    
}
/**
 * edit meeting getter - unused
 * @param meet_id
 * @param model
 * @return
 */
@GetMapping("edit-meet")
public String edit_meet(@RequestParam String meet_id, Model model) {


        //if null or blank, return error view
        if (meet_id == null || meet_id.isBlank()){

            model.addAttribute("error", "No such meeting");
            return "error";
        }
        //if parsing int returns an excpetion or negative, reject and return error view
        try {if (Integer.parseInt(meet_id) <= 0){

            model.addAttribute("error", "No such meeting");
            return "error";
        }} catch (NumberFormatException e){
                    model.addAttribute("error", "Incorrect meet_id format");
            return "error";
        }
        //if it returns a meeting from mdr, then process info
        if (mdr.GetMeetingFromMeetId(Integer.parseInt(meet_id) )!= null){
            //get details from mdr 
        meeting meet = mdr.GetMeetingFromMeetId(Integer.parseInt(meet_id));

    ArrayList<user> users = mdr.GetUsersFromMeeting(Integer.parseInt(meet_id));
    admin_user au = mdr.GetAdminUserFromMeetingId(Integer.parseInt(meet_id));
            //add models to model, for rendering in view
    model.addAttribute("au", au) ;
    model.addAttribute("meet", meet);
    model.addAttribute("users", users);

        } else {
            //if it is null, return error
                model.addAttribute("error", "No such meeting");
return "error";
}

    return "redirect:/edit-meet?meet_id=" + meet_id;

    
}





//add postmapping constructors for submitting forms



/**
 * create meeting post mapping
 * @param meet
 * @param model
 * @return
 */
@PostMapping("create-meet")
public String createMeeting( @ModelAttribute   meeting meet, Model model) {
    
    //if meet is null, return error view
    if (meet == null){
         model.addAttribute("error", "No such meeting");
        return "error";
    }
    //if name is null or blank return error view
    if (meet.GetMeetingName() == null || meet.GetMeetingName().isBlank()){
        model.addAttribute("error", "Name may not be null");
        return "error";
    }
    //if description is null or blank return error view
        if (meet.GetMeetingDescription() == null || meet.GetMeetingDescription().isBlank()){
        model.addAttribute("error", "Description may not be null");
        return "error";
    }
    //if name is too long return error view
    if (meet.GetMeetingName().length() > 100){


                model.addAttribute("error", "Name may not exceed 59 characters");
        return "error";

    }

    //if desc is null or blank return error view
    if (meet.GetMeetingDescription().length() > 150){


                model.addAttribute("error", "Name may not exceed 59 characters");
        return "error";

    }
    //set admin user to 1
        meet.setAdminUserId(1);
        //return
     return "redirect:/view-meet?meet_id="+mdr.CreateMeeting(meet.GetMeetingName(), meet.GetMeetingDescription(),meet.GetAdminUserId()); 
    
   
}





/**
 * add availability
 * @param ava
 * @param model
 * @return
 */
@PostMapping(path = "view-meet", params = "userId")
public String view_meet(@ModelAttribute availability ava, Model model) {


    //if posted model is null, return error view
    if (ava == null){
 model.addAttribute("error", "Null availability");
        return "error";

    }
    //if user id is negative return error view
if (ava.GetUserId() <= 0){
model.addAttribute("error", "Null availability user");
return "error";
}
//if the user is negativ, or user does not exist return error view
    if (ava.GetUserId() <= 0 || mdr.GetUsers().stream().filter(x -> x.GetUserId() == ava.GetUserId()).findFirst().orElse(null) == null){
model.addAttribute("error", "Null user");
return "error";
    }

    //get the user model 
    ArrayList<user> users = mdr.GetUsers();
    int usersMeetingId = 0;
    for (user u: users){
        if (u.GetUserId() == ava.GetUserId()) {
            usersMeetingId = u.GetMeetingId();
        }
    }

    //if we got the id,
    if (usersMeetingId != 0) {


        //now we check for time being correct, check for nulls, 
         if (ava.GetEndTime() == null || ava.GetStartTime() == null){
            model.addAttribute("error", "End time or start time may not be null");
            return  "error";
         } else {
            //check to make sure start is before end, and they are not equal
        if (ava.GetEndTime().isBefore(ava.GetStartTime()) || ava.GetEndTime().equals(ava.GetStartTime())){
            model.addAttribute("error", "End time may not be before start Time");
return  "error";
        } else {
            //make sure they are in proper increments of 15 min
            if ((ava.GetEndTime().getMinute() % 15 != 0) ||(ava.GetStartTime().getMinute() % 15 != 0)){
            model.addAttribute("error", "End time and start time must be an increment of 15 min");
            return "error";
            } else {
                //create
                    mdr.CreateAvailability(ava);

            }
        }
         }

        
    } else {
        return "error";
    }
    //redirect to view meet
   return "redirect:/view-meet?meet_id="+usersMeetingId;
}


/**
 * Add user post mapping
 * @param user
 * @param model
 * @return
 */
@PostMapping(path = "view-meet", params = "action=user")
public String view_meet(@ModelAttribute user user, Model model) {
    //if user model is null return error view
        if (user == null){
  model.addAttribute("error", "Null user");
        return "error";

    }

    //if usrrname is null or blank return error view
    if (user.GetUserName() == null || user.GetUserName().isBlank()){

         model.addAttribute("error", "No user");
         return "error";
    }

    //if user id is negative return error view
if (user.GetMeetingId() <= 0){
model.addAttribute("error", "Null user meeting");
return "error";
}
//if meeting id is negative or not exist in database return error view
    if (user.GetMeetingId() <= 0 || mdr.GetMeetings().stream().filter(x -> x.GetMeetingId() == user.GetMeetingId()).findFirst().orElse(null) == null){
model.addAttribute("error", "Null meeting");
return "error";
    }
    //if username is too long return error view
       if (user.GetUserName().length() > 59){


                model.addAttribute("error", "Name may not exceed 59 characters");
        return "error";

    }

    //create user amd redirect to view-meet

    //System.out.print(user.GetUserName());
    int newUserId = mdr.CreateUser(user);
    int usersMeetingId = user.GetMeetingId();
    return "redirect:/view-meet?meet_id="+usersMeetingId;
    
}


/**
 * Add booking post mapping 
 * @param bok
 * @param model
 * @return
 */
@PostMapping(path = "view-meet", params = "action=book")
public String view_meet(@ModelAttribute booking bok,Model model) {




        //if book is null return error view
            if (bok == null){
  model.addAttribute("error", "Null book");
        return "error";
            }
            //if id is negative return error view
if (bok.GetMeetingId() <= 0){
model.addAttribute("error", "Null booking meeting");
return "error";
}
//if meeting id is negative,, or does not exist in database return error view
    if (bok.GetMeetingId() <= 0 || mdr.GetMeetings().stream().filter(x -> x.GetMeetingId() == bok.GetMeetingId()).findFirst().orElse(null) == null){
model.addAttribute("error", "Null meeting");
return "error";
    }


//now we check for time being correct, check for nulls, 
    if (bok.GetEndTime() == null || bok.GetStartTime() == null ){
            model.addAttribute("error", "End time or start time may not be null or in wrong format");
            return "error";
    } else {
        //check to make sure start is before end, and they are not equal
        if (bok.GetEndTime().isBefore(bok.GetStartTime()) || bok.GetEndTime().equals(bok.GetStartTime())){
            model.addAttribute("error", "End time may not be before start Time");
            return "error";
        } else {
            //make sure they are in proper increments of 15 min
            if ((bok.GetEndTime().getMinute() % 15 != 0) ||(bok.GetStartTime().getMinute() % 15 != 0)){
            model.addAttribute("error", "End time and start time must be an increment of 15 min");
            return "error";
            } else {

                //create booking
                    mdr.CreateBooking(bok);

            }

        }
    }
    //redirect to view meet
    return "redirect:/view-meet?meet_id="+bok.GetMeetingId();
}

/**
 * Remove user post mapping 
 * @param user_id
 * @param model
 * @return
 */
@PostMapping(path = "view-meet", params = "action=kickuser")
public String view_meet(int user_id, Model model) {



   //if user is negative or not exist in database, then return error view
    if (user_id <= 0 || mdr.GetUsers().stream().filter(x -> x.GetUserId() == user_id).findFirst().orElse(null) == null){
model.addAttribute("error", "Null user");
return "error";
    }

    //get the id of meeting id
    int id = mdr.GetUsers().stream().filter(x -> x.GetUserId() == user_id).findFirst().orElse(null).GetMeetingId() ;
    //kick user
    mdr.KickUser(user_id);
        //System.out.print("kick " + user_id);
    //return redirect to meeting id
    return "redirect:/view-meet?meet_id=" + id;
    
}
/**
 * Remove Availability post mapping 
 * @param availabilityId
 * @param userId
 * @param model
 * @return
 */
@PostMapping(path = "view-meet", params = "action=kickavailability")
public String view_meet_del_av(@RequestParam String availabilityId, String userId, Model model) {


    //if availability id null return error view
    if (availabilityId == null){
  model.addAttribute("error", "Null availability");
        return "error";
            }


    //if availability id is not parsable as int or, or negative, or not exist in database, then return error view
    try { if (Integer.parseInt(availabilityId) <= 0 || mdr.GetAvailability().stream().filter(x -> x.GetAvailabilityId() == Integer.parseInt(availabilityId)).findFirst().orElse(null) == null){
            model.addAttribute("error", "Null availability");
            return "error";
    } }catch (NumberFormatException e){
        //return error view
        model.addAttribute("error", "availibty id non numeric");
        return "error";
    }



    //if user id is not parsable as int or, or negative, or not exist in database, then return error view
       try {   if (Integer.parseInt(userId) <= 0 || mdr.GetUsers().stream().filter(x -> x.GetUserId() == Integer.parseInt(userId)).findFirst().orElse(null) == null){
model.addAttribute("error", "Null user");
return "error";
    }}catch (NumberFormatException e){
        //return error view
        model.addAttribute("error", "user id non numeric");
        return "error";
    }

    //for all user, find the id
    ArrayList<user> users = mdr.GetUsers();

    int usersMeetingId = 0;
    for (user u: users){
        if (u.GetUserId() == Integer.parseInt(userId)) {
            usersMeetingId = u.GetMeetingId();
        }
    }
    //if negative return error view
    if (usersMeetingId <= 0){
        model.addAttribute("error", "no user found");
        return "error";
    }
    //delete it and redirect to view-meet
    mdr.DeleteAvailability(Integer.parseInt(availabilityId));
   return "redirect:/view-meet?meet_id="+usersMeetingId;   
}





}
