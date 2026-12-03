package com.example.demo;

import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
 

@Controller 
public class index_controller {
    

meeting_data_repository mdr;
index_controller() {
    mdr = new meeting_data_repository();

}
index_controller(meeting_data_repository mdr) {this.mdr = mdr;}

public meeting_data_repository getMdr() {return mdr;}
public void setMdr(meeting_data_repository mdr) {this.mdr = mdr;}

@GetMapping("/create-meet")
public String create_meet(Model model) {
    return "create-meet";

    
}
@GetMapping("")
public String index(Model model) {
    return "index";

    
}

@GetMapping("view-meet")
public String view_meet(@RequestParam String meet_id, Model model) {
    meeting meet = mdr.GetMeetingFromMeetId(Integer.parseInt(meet_id));
    ArrayList<availability> availabilities = new ArrayList<>();
    ArrayList<user> users = mdr.GetUsersFromMeeting(Integer.parseInt(meet_id));
    admin_user au = mdr.GetAdminUserFromMeetingId(Integer.parseInt(meet_id));
    System.out.print(meet.GetMeetingName());
    for (user u: users){
        availabilities.addAll(mdr.GetAvailabilityFromUserId(u.GetUserId()));
    }
    //model.addAttribute(mdr.GetAvailableTimes(Integer.parseInt(meet_id)));
    model.addAttribute("availabilities", availabilities);
    model.addAttribute("au", au) ;
    model.addAttribute("meet", meet);
    model.addAttribute("users", users);


    ArrayList<booking> books = mdr.GetBookingFromMeeting(Integer.parseInt(meet_id));
    if (books.size() > 0){
        model.addAttribute("books", books);
    }

    return "view-meet";

    
}

@GetMapping("edit-meet")
public String edit_meet(@RequestParam String meet_id, Model model) {
        meeting meet = mdr.GetMeetingFromMeetId(Integer.parseInt(meet_id));

    ArrayList<user> users = mdr.GetUsersFromMeeting(Integer.parseInt(meet_id));
    admin_user au = mdr.GetAdminUserFromMeetingId(Integer.parseInt(meet_id));

    model.addAttribute("au", au) ;
    model.addAttribute("meet", meet);
    model.addAttribute("users", users);


    return "edit-meet";

    
}







//add postmapping constructors for submitting forms




@PostMapping("create-meet")
public String createMeeting( @ModelAttribute   meeting meet) {
    



     return "redirect:/view-meet?meet_id="+mdr.CreateMeeting(meet.GetMeetingName(), meet.GetMeetingDescription(),meet.GetAdminUserId()); 
    //return "redirect:/view-meet";
   
}




@PostMapping(path = "view-meet", params = "userId")
public String view_meet(@ModelAttribute availability model) {
    ArrayList<user> users = mdr.GetUsers();
    int usersMeetingId = 0;
    for (user u: users){
        if (u.GetUserId() == model.GetUserId()) {
            usersMeetingId = u.GetMeetingId();
        }
    }
    if (usersMeetingId != 0) {
        mdr.CreateAvailability(model);
    }
   return "redirect:/view-meet?meet_id="+usersMeetingId;
}

@PostMapping(path = "view-meet", params = "action=user")
public String view_meet(@ModelAttribute user model) {
System.out.print(model.GetUserName());
    int newUserId = mdr.CreateUser(model);
    int usersMeetingId = model.GetMeetingId();
    return "redirect:/view-meet?meet_id="+usersMeetingId;
    
}

@PostMapping(path = "view-meet", params = "action=book")
public String view_meet(@ModelAttribute booking model) {
    mdr.CreateBooking(model);
    return "redirect:/view-meet";
}
@PostMapping(path = "view-meet", params = "action=kickuser")
public String view_meet(int user_id) {
    mdr.KickUser(user_id);
        System.out.print("kick " + user_id);

    return "redirect:/view-meet";
    
}

@PostMapping(path = "view-meet", params = "action=kickavailability")
public String view_meet_del_av(@RequestParam String availabilityId, String userId) {

    ArrayList<user> users = mdr.GetUsers();
    int usersMeetingId = 0;
    for (user u: users){
        if (u.GetUserId() == Integer.parseInt(userId)) {
            usersMeetingId = u.GetMeetingId();
        }
    }
    mdr.DeleteAvailability(Integer.parseInt(availabilityId));
   return "redirect:/view-meet?meet_id="+usersMeetingId;   
}


}
