package com.example.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.springframework.util.Assert;




import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import java.util.ArrayList;



public class EquivalenceTest {
    

    MockMvc mv;
    index_controller ic;
    meeting_data_repository mdr;
    site_context sc;

    //create a temp path
    @TempDir
    Path tempDir;
    @BeforeEach 
    void init(){

      //creates new test database each time
    mdr = new meeting_data_repository(sc =new site_context("jdbc:sqlite:" + tempDir.resolve("schedule.db")));


    ic = new index_controller(mdr);
      //add sample data
    sc.PurgeDB();
    sc.AddSampleData();
    //builds mockmvc
    this.mv = MockMvcBuilders.standaloneSetup(ic).build();
    }

       @Test 
    void EquivalenceTestAddUser() throws Exception{

        //domain for 
        ArrayList<String> UserNamesShouldPass = new ArrayList<>();
                ArrayList<String> UserNamesShouldFail= new ArrayList<>();

        UserNamesShouldFail.add("    "); // Test ID 1: expected: fail, whitespace 
        UserNamesShouldFail.add("");// Test ID 2: expected: fail, empty string
        UserNamesShouldFail.add(null);// Test ID 3: expected: fail, nothing
        UserNamesShouldFail.add("11111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111");
        //Test id 60, expected fail, too long

        UserNamesShouldPass.add("'''''''");// Test ID 4: expected: pass, strange character
        UserNamesShouldPass.add(" james1");// Test ID 5: expected: pass, mixed 
        UserNamesShouldPass.add("james");//  Test ID 6:expected: pass, nominal
        UserNamesShouldPass.add("1");// Test ID 7: expected: pass, numeric
      

        ArrayList<Integer> MeetingIdsShouldPass = new ArrayList<>();
        ArrayList<Integer> MeetingIdsShouldFail = new ArrayList<>();


        MeetingIdsShouldPass.add(2);// Test Id 8, expected: pass, proper 



        MeetingIdsShouldFail.add(0);//Test Id 9, expected: fail, invalid input
        MeetingIdsShouldFail.add(-1);// Test Id 10, expected: fail, negative input
        MeetingIdsShouldFail.add(5);// Test Id 11, expected: fail, not a valid meeting id 


        

      //create and post meeting ID 2 for testing
      mv.perform(post("/create-meet").param("meetingName", "my-meetinng").param("meetingDescription", "my-meetingn")
      .param("adminUserId", "1")).andExpect(redirectedUrl("/view-meet?meet_id=2"));
        
        // test meeting added correctly 
        var meet2 = sc.GetMeeting(2);
        assertEquals(meet2.GetMeetingName() , "my-meetinng");
                assertEquals(meet2.GetMeetingDescription() , "my-meetingn");
                assertEquals(meet2.GetAdminUserId(), 1);
                                assertFalse(meet2.GetAdminUserId() != 1);


                                //for each passing meeting id, add the user
        for (Integer s: MeetingIdsShouldPass){
    

          // add user 
      mv.perform(post("/view-meet").param("userName", "james").param("meetingId", Integer.toString(s)).param("action", "user")
      ).andExpect(redirectedUrl("/view-meet?meet_id=2"));
        
        //grab that user
        var user =sc.GetUsers().stream().filter(m -> (m.GetMeetingId() == 2 && m.GetUserName().equals("james"))).findFirst().orElse(null);
        //assert the same
        assertEquals("james", user.GetUserName() );
    }

    
 for (Integer s: MeetingIdsShouldFail){

      //post add a user and expect the redirect to error
      mv.perform(post("/view-meet").param("userName", "james").param("meetingId", Integer.toString(s)).param("action", "user")
      ).andExpect(view().name("error"));
        

    }








int i =2;
        for (String s: UserNamesShouldPass){
            i++;
      mv.perform(post("/create-meet").param("meetingName", "my-meetinng").param("meetingDescription", "my-meetingn")
      .param("adminUserId", "1")).andExpect(redirectedUrl("/view-meet?meet_id="+i));
        
        
        var meet = sc.GetMeeting(i);
        assertEquals(meet.GetMeetingName() , "my-meetinng");
                assertEquals(meet.GetMeetingDescription() , "my-meetingn");
                assertEquals(meet.GetAdminUserId(), 1);
                                assertFalse(meet.GetAdminUserId() != 1);


      mv.perform(post("/view-meet").param("userName", s).param("meetingId", Integer.toString(i)).param("action", "user")
      ).andExpect(redirectedUrl("/view-meet?meet_id="+i));
        
        
      int meets=i;
        var user =sc.GetUsers().stream().filter(m -> (m.GetMeetingId() == meets && m.GetUserName().equals(s))).findFirst().orElse(null);

        assertEquals(s, user.GetUserName() );
    }

    
 for (String s: UserNamesShouldFail){
    i++;
              mv.perform(post("/create-meet").param("meetingName", "my-meetinng").param("meetingDescription", "my-meetingn")
      .param("adminUserId", "1")).andExpect(redirectedUrl("/view-meet?meet_id=" + i));
        
        
        var meet = sc.GetMeeting(i);
        assertEquals(meet.GetMeetingName() , "my-meetinng");
                assertEquals(meet.GetMeetingDescription() , "my-meetingn");
                assertEquals(meet.GetAdminUserId(), 1);
                                assertFalse(meet.GetAdminUserId() != 1);


      mv.perform(post("/view-meet").param("userName", s).param("meetingId", Integer.toString(i)).param("action", "user")
      ).andExpect(view().name("error"));
        

    }


    }

   @Test 
    void EquivalenceTestKickUser() throws Exception{

        //domain for 
        ArrayList<Integer> UserIdsShouldPass = new ArrayList<>();
        ArrayList<Integer> UserIdsShouldFail = new ArrayList<>();


        UserIdsShouldPass.add(4);// Test Case 12: expected: pass



        UserIdsShouldFail.add(0);// Test Case 13: expected: fail, invalid
        UserIdsShouldFail.add(-1);// Test Case 14: expected: fail, negative id
        UserIdsShouldFail.add(5);// Test Case 15:  expected: fail, not a user



        int i =1;
        for (int s: UserIdsShouldPass){
            i++;
      mv.perform(post("/create-meet").param("meetingName", "my-meetinng").param("meetingDescription", "my-meetingn")
      .param("adminUserId", "1")).andExpect(redirectedUrl("/view-meet?meet_id="+i));
        
        
        var meet = sc.GetMeeting(i);
        assertEquals(meet.GetMeetingName() , "my-meetinng");
                assertEquals(meet.GetMeetingDescription() , "my-meetingn");
                assertEquals(meet.GetAdminUserId(), 1);
                                assertFalse(meet.GetAdminUserId() != 1);


      mv.perform(post("/view-meet").param("userName", "james").param("meetingId", Integer.toString(i)).param("action", "user")
      ).andExpect(redirectedUrl("/view-meet?meet_id="+i));
        
        
      int meets=i;
        var user =sc.GetUsers().stream().filter(m -> (m.GetMeetingId() == meets && m.GetUserName().equals("james"))).findFirst().orElse(null);

        assertEquals("james", user.GetUserName() );

    mv.perform(post("/view-meet").param("user_id", Integer.toString(s)).param("action", "kickuser")
    ).andExpect(redirectedUrl("/view-meet?meet_id="+i));



    assertEquals(null, sc.GetUsers().stream().filter(m -> m.GetUserId() == 4).findFirst().orElse(null));
        


    }


        for (int s: UserIdsShouldFail){
            i++;
      mv.perform(post("/create-meet").param("meetingName", "my-meetinng").param("meetingDescription", "my-meetingn")
      .param("adminUserId", "1")).andExpect(redirectedUrl("/view-meet?meet_id="+i));
        
        
        var meet = sc.GetMeeting(i);
        assertEquals(meet.GetMeetingName() , "my-meetinng");
                assertEquals(meet.GetMeetingDescription() , "my-meetingn");
                assertEquals(meet.GetAdminUserId(), 1);
                                assertFalse(meet.GetAdminUserId() != 1);


      mv.perform(post("/view-meet").param("userName", "james").param("meetingId", Integer.toString(i)).param("action", "user")
      ).andExpect(redirectedUrl("/view-meet?meet_id="+i));
        
        
      int meets=i;
        var user =sc.GetUsers().stream().filter(m -> (m.GetMeetingId() == meets && m.GetUserName().equals("james"))).findFirst().orElse(null);

        assertEquals("james", user.GetUserName() );

    mv.perform(post("/view-meet").param("user_id", Integer.toString(s)).param("action", "kickuser")
    ).andExpect(view().name("error"));



    assertNotEquals(user, null);
        
    mv.perform(post("/view-meet").param("user_id", "4").param("action", "kickuser")
    ).andExpect(redirectedUrl("/view-meet?meet_id="+i));

    }
        

    }

    


public record TimeHelper ( String startTime,  String endTime) {}
       @Test 
    void EquivalenceTestAddBooking() throws Exception{

        //domain for 
        ArrayList<TimeHelper> TimeShouldPass = new ArrayList<>();
                ArrayList<TimeHelper> TimeShouldFail= new ArrayList<>();





        TimeShouldPass.add(new TimeHelper("00:30", "01:00")); // Test Case 16: expected: pass, valid times



        TimeShouldFail.add(new TimeHelper(null, null)); // Test Case 17: expected: fail, null times
        TimeShouldFail.add(new TimeHelper(null, "01:00")); // Test Case 18: expected: fail, null start
        TimeShouldFail.add(new TimeHelper("01:00", null)); // Test Case 19: expected: fail, null end

        TimeShouldFail.add(new TimeHelper("10:00", "01:00")); // Test Case 20: expected: fail. startTime after endTime
        TimeShouldFail.add(new TimeHelper("10:00", "10:00")); // Test Case 21: expected: fail, startTime = endTime
        TimeShouldFail.add(new TimeHelper("10:01", "10:15")); // Test Case 22: expected: fail, not a 15 min interval start
        TimeShouldFail.add(new TimeHelper("10:00", "10:16")); // Test Case 23: expected: failnot a 15 min interval end



        ArrayList<Integer> MeetingIdsShouldPass = new ArrayList<>();
        ArrayList<Integer> MeetingIdsShouldFail = new ArrayList<>();


        MeetingIdsShouldPass.add(2);// Test Case 24: expected: pass, valid meet



        MeetingIdsShouldFail.add(0);// Test Case 25: expected: pass, invalid meet_id
        MeetingIdsShouldFail.add(-1);// Test Case 26: expected: pass, negative meet_id
        MeetingIdsShouldFail.add(5);// Test Case 27: expected: fail, not a meet_id
  


      mv.perform(post("/create-meet").param("meetingName", "my-meetinng").param("meetingDescription", "my-meetingn")
      .param("adminUserId", "1")).andExpect(redirectedUrl("/view-meet?meet_id=2"));
        
        
        var meet2 = sc.GetMeeting(2);
        assertEquals(meet2.GetMeetingName() , "my-meetinng");
                assertEquals(meet2.GetMeetingDescription() , "my-meetingn");
                assertEquals(meet2.GetAdminUserId(), 1);
                                assertFalse(meet2.GetAdminUserId() != 1);

        for (Integer s: MeetingIdsShouldPass){
    


      mv.perform(post("/view-meet").param("meetingId", Integer.toString(s)).param("weekDay", "Tuesday").param("startTime", "00:30").param("endTime", "00:45")
      .param("action", "book")).andExpect(redirectedUrl("/view-meet?meet_id=2"));
        
        
        var book =sc.GetBookings().stream().filter(m -> (m.GetMeetingId() == 2 && m.GetStartTime().toString().equals("00:30"))).findFirst().orElse(null);
        assertEquals(book.GetEndTime().toString(), "00:45"  );
    }

    
 for (Integer s: MeetingIdsShouldFail){



      mv.perform(post("/view-meet").param("meetingId", Integer.toString(s)).param("weekDay", "Tuesday").param("startTime", "00:30").param("endTime", "00:45")
      .param("action", "book")).andExpect(view().name("error"));
        

    }








int i =2;
        for (TimeHelper s: TimeShouldPass){
            i++;
      mv.perform(post("/create-meet").param("meetingName", "my-meetinng").param("meetingDescription", "my-meetingn")
      .param("adminUserId", "1")).andExpect(redirectedUrl("/view-meet?meet_id="+i));
        
        
        var meet = sc.GetMeeting(i);
        assertEquals(meet.GetMeetingName() , "my-meetinng");
                assertEquals(meet.GetMeetingDescription() , "my-meetingn");
                assertEquals(meet.GetAdminUserId(), 1);
                                assertFalse(meet.GetAdminUserId() != 1);


      mv.perform(post("/view-meet").param("meetingId", Integer.toString(i)).param("weekDay", "Tuesday").param("startTime", s.startTime()).param("endTime", s.endTime())
      .param("action", "book")).andExpect(redirectedUrl("/view-meet?meet_id="+i));
        
        int meets =i;
        var book =sc.GetBookings().stream().filter(m -> (m.GetMeetingId() == meets && m.GetStartTime().toString().equals(s.startTime()))).findFirst().orElse(null);
        assertEquals(book.GetEndTime().toString(),s.endTime() );
    }

    
 for (TimeHelper s: TimeShouldFail){
    i++;
      mv.perform(post("/create-meet").param("meetingName", "my-meetinng").param("meetingDescription", "my-meetingn")
      .param("adminUserId", "1")).andExpect(redirectedUrl("/view-meet?meet_id="+i));
        
        
        var meet = sc.GetMeeting(i);
        assertEquals(meet.GetMeetingName() , "my-meetinng");
                assertEquals(meet.GetMeetingDescription() , "my-meetingn");
                assertEquals(meet.GetAdminUserId(), 1);
                                assertFalse(meet.GetAdminUserId() != 1);


      mv.perform(post("/view-meet").param("meetingId", Integer.toString(i)).param("weekDay", "Tuesday").param("startTime", s.startTime()).param("endTime", s.endTime())
      .param("action", "book")).andExpect(view().name("error"));


        

    }


    }





       @Test 
    void EquivalenceTestAddAvailability() throws Exception{

        //domain for 
        ArrayList<TimeHelper> TimeShouldPass = new ArrayList<>();
                ArrayList<TimeHelper> TimeShouldFail= new ArrayList<>();





        TimeShouldPass.add(new TimeHelper("00:30", "01:00")); // Test Case 28, expected: pass, valid times



        TimeShouldFail.add(new TimeHelper(null, null)); // Test Case 29,expected: fail, null time
        TimeShouldFail.add(new TimeHelper(null, "01:00")); // Test Case 30,expected: fail, null startTime
                TimeShouldFail.add(new TimeHelper("00:30", null)); // Test Case 31,expected: fail, null startTime

        TimeShouldFail.add(new TimeHelper("10:00", "01:00")); // Test Case 32,expected: fail, startTime After endTime
        TimeShouldFail.add(new TimeHelper("10:00", "10:00")); // Test Case 33,expected: fail, startTime = endTime
        TimeShouldFail.add(new TimeHelper("10:01", "10:15")); // Test Case 34, expected: fail, startTime not in 15 minute interval
        TimeShouldFail.add(new TimeHelper("10:00", "10:16")); // Test Case 35, expected: fail,endTime not in 15 minute interval


        ArrayList<Integer> UserIdsShouldPass = new ArrayList<>();
        ArrayList<Integer> UserIdsShouldFail = new ArrayList<>();


        UserIdsShouldPass.add(1);// Test Case 36, expected: pass



        UserIdsShouldFail.add(0);// Test Case 37,expected: fail, invalid user_id
        UserIdsShouldFail.add(-1);// Test Case 38,expected: fail, negative user_id
        UserIdsShouldFail.add(5);// Test Case 39,expected: fail, does not refer to user_id



      mv.perform(post("/create-meet").param("meetingName", "my-meetinng").param("meetingDescription", "my-meetingn")
      .param("adminUserId", "1")).andExpect(redirectedUrl("/view-meet?meet_id=2"));
        
        
        var meet2 = sc.GetMeeting(2);
        assertEquals(meet2.GetMeetingName() , "my-meetinng");
                assertEquals(meet2.GetMeetingDescription() , "my-meetingn");
                assertEquals(meet2.GetAdminUserId(), 1);
                                assertFalse(meet2.GetAdminUserId() != 1);

        for (Integer s: UserIdsShouldPass){
    


      mv.perform(post("/view-meet").param("userId",Integer.toString(s)).param("weekDay", "Tuesday").param("startTime", "00:30").param("endTime", "00:45")
      .param("repeating", "1")).andExpect(redirectedUrl("/view-meet?meet_id=1"));

              var user = sc.GetAvailabilityFromUserId(1).stream().filter(u-> u.GetStartTime().toString().equals("00:30")).findFirst().orElse(null);
        assertEquals("00:45", user.GetEndTime().toString() );
    }

    
 for (Integer s: UserIdsShouldFail){


      mv.perform(post("/view-meet").param("userId",Integer.toString(s)).param("weekDay", "Tuesday").param("startTime", "00:30").param("endTime", "00:45")
      .param("repeating", "1")).andExpect(view().name("error"));

                var user = sc.GetAvailabilityFromUserId(1).stream().filter(u-> u.GetStartTime().toString().equals("00:30")).findFirst().orElse(null);
        assertEquals("00:45", user.GetEndTime().toString() );

    }








int i =3;
        for (TimeHelper s: TimeShouldPass){
            i++;
      mv.perform(post("/view-meet").param("userName", "james4").param("meetingId", "2").param("action", "user")
      ).andExpect(redirectedUrl("/view-meet?meet_id=2"));
        
        
 




      mv.perform(post("/view-meet").param("userId", Integer.toString(i)).param("weekDay", "Tuesday").param("startTime", s.startTime()).param("endTime", s.endTime())
      .param("repeating", "1")).andExpect(redirectedUrl("/view-meet?meet_id=2"));
        
        
        var user = sc.GetAvailabilityFromUserId(i).stream().filter(u-> u.GetStartTime().toString().equals("00:30")).findFirst().orElse(null);
        assertEquals(s.endTime(), user.GetEndTime().toString() );
    }

    
 for (TimeHelper s: TimeShouldFail){
            i++;
      mv.perform(post("/view-meet").param("userName", "james4").param("meetingId", "2").param("action", "user")
      ).andExpect(redirectedUrl("/view-meet?meet_id=2"));
        
        
 




      mv.perform(post("/view-meet").param("userId", Integer.toString(i)).param("weekDay", "Tuesday").param("startTime", s.startTime()).param("endTime", s.endTime())
      .param("repeating", "1")).andExpect(view().name("error"));


        

    }


    }

@Test 
    void EquivalenceTestKickAvailibility() throws Exception{

        //domain for 
        ArrayList<Integer> AvailibilityIdsShouldPass = new ArrayList<>();
        ArrayList<Integer> AvailibilityIdsShouldFail = new ArrayList<>();


        AvailibilityIdsShouldPass.add(4);// TestCase 40: expected: pass, valid availability_id



        AvailibilityIdsShouldFail.add(0);//TestCase 41:  expected: fail, invalid availability_id
        AvailibilityIdsShouldFail.add(-1);// TestCase 42: expected: fail, negative availability_id
        AvailibilityIdsShouldFail.add(100);// TestCase 43: expected: fail, availability_id does not refer to availabilkity



        int i =3;

        for (int s: AvailibilityIdsShouldPass){
            i++;
   
      mv.perform(post("/view-meet").param("userName", "james4").param("meetingId", "1").param("action", "user")
      ).andExpect(redirectedUrl("/view-meet?meet_id=1"));
        




mv.perform(post("/view-meet").param("userId", Integer.toString(i)).param("availabilityId", Integer.toString(s)).param("action", "kickavailability")
    ).andExpect(redirectedUrl("/view-meet?meet_id=1"));
        

    int user =i;
    assertEquals(null, sc.GetAvailability().stream().filter(m -> m.GetUserId() == user).findFirst().orElse(null));
        

    }


        for (int s: AvailibilityIdsShouldFail){
            i++;
        
          mv.perform(post("/view-meet").param("userName", "james4").param("meetingId", "1").param("action", "user")
      ).andExpect(redirectedUrl("/view-meet?meet_id=1"));
        




mv.perform(post("/view-meet").param("userId", Integer.toString(i)).param("availabilityId", Integer.toString(s)).param("action", "kickavailability")
    ).andExpect(view().name("error"));
    }
        

    }


       @Test 
    void EquivalenceTestAddMeeting() throws Exception{

        ArrayList<String> MeetingNameShouldPass = new ArrayList<>();
                ArrayList<String> MeetingNameShouldFail = new ArrayList<>();
                ArrayList<String> MeetingDescriptionShouldPass= new ArrayList<>();
                ArrayList<String> MeetingDescriptionShouldFail= new ArrayList<>();

        MeetingNameShouldFail.add("    "); // Test ID 44: expected: fail, whitespace 
        MeetingNameShouldFail.add("");// Test ID 45: expected: fail, empty string
        MeetingNameShouldFail.add(null);// Test ID 46: expected: fail, nothing


        MeetingNameShouldPass.add("'''''''");// Test ID 47: expected: pass, strange character
        MeetingNameShouldPass.add(" test1");// Test ID 48: expected: pass, mixed 
        MeetingNameShouldPass.add("test");//  Test ID 49:expected: pass, nominal
        MeetingNameShouldPass.add("1");// Test ID 50: expected: pass, numeric


        MeetingDescriptionShouldFail.add("    "); // Test ID 51: expected: fail, whitespace 
        MeetingDescriptionShouldFail.add("");// Test ID 52: expected: fail, empty string
        MeetingDescriptionShouldFail.add(null);// Test ID 53: expected: fail, nothing


        MeetingDescriptionShouldPass.add("'''''''");// Test ID 54: expected: pass, strange character
        MeetingDescriptionShouldPass.add(" test1");// Test ID 55: expected: pass, mixed 
        MeetingDescriptionShouldPass.add("test");//  Test ID 56:expected: pass, nominal
        MeetingDescriptionShouldPass.add("1");// Test ID 57: expected: pass, numeric
        MeetingDescriptionShouldFail.add("11111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111");
        // Test ID 58: expected fail: too long
        MeetingNameShouldFail.add("11111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111");
        // Test ID 59: expected fail: too long






      int i =1;
        for (String s: MeetingNameShouldPass){
          i++;
      mv.perform(post("/create-meet").param("meetingName",s).param("meetingDescription", "my-meetingn")
      .param("adminUserId", "1")).andExpect(redirectedUrl("/view-meet?meet_id="+ Integer.toString(i)));
        
        
        var meet = sc.GetMeeting(i);
        assertEquals(meet.GetMeetingName() , s);
                assertEquals(meet.GetMeetingDescription() , "my-meetingn");
                assertEquals(meet.GetAdminUserId(), 1);
                                assertFalse(meet.GetAdminUserId() != 1);


        }
for (String s: MeetingNameShouldFail){
   
      mv.perform(post("/create-meet").param("meetingName",s).param("meetingDescription", "my-meetingn")
      .param("adminUserId", "1")).andExpect(view().name("error"));
        
        

        }



        for (String s: MeetingDescriptionShouldPass){
          i++;
      mv.perform(post("/create-meet").param("meetingName","my-meeting").param("meetingDescription", s)
      .param("adminUserId", "1")).andExpect(redirectedUrl("/view-meet?meet_id="+ Integer.toString(i)));
        
        
        var meet = sc.GetMeeting(i);
        assertEquals(meet.GetMeetingName() , "my-meeting");
                assertEquals(meet.GetMeetingDescription() , s);
                assertEquals(meet.GetAdminUserId(), 1);
                                assertFalse(meet.GetAdminUserId() != 1);


        }
for (String s: MeetingDescriptionShouldFail){
  
      mv.perform(post("/create-meet").param("meetingName","my-meeting").param("meetingDescription", s)
      .param("adminUserId", "1")).andExpect(view().name("error"));
        
        

        }





    }

}


