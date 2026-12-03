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
    @TempDir
    Path tempDir;
    @BeforeEach 
    void init(){

mdr = new meeting_data_repository(sc =new site_context("jdbc:sqlite:" + tempDir.resolve("schedule.db")));


ic = new index_controller(mdr);

sc.PurgeDB();
sc.AddSampleData();

this.mv = MockMvcBuilders.standaloneSetup(ic).build();
    }

       @Test 
    void EquivalenceTestAddUser() throws Exception{

        //domain for 
        ArrayList<String> UserNamesShouldPass = new ArrayList<>();
                ArrayList<String> UserNamesShouldFail= new ArrayList<>();

        UserNamesShouldFail.add("    "); // expected: fail
        UserNamesShouldFail.add("");// expected: fail
                UserNamesShouldFail.add(" ");// expected: fail
                UserNamesShouldFail.add("\n");// expected: fail

        UserNamesShouldPass.add("'''''''");// expected: pass
        UserNamesShouldPass.add(" james");// expected: pass
        UserNamesShouldPass.add(" jamesawd1");// expected: pass


        UserNamesShouldPass.add("james");// expected: pass
        UserNamesShouldPass.add("1");// expected: pass
        UserNamesShouldFail.add(null);// expected: fail

        ArrayList<Integer> MeetingIdsShouldPass = new ArrayList<>();
        ArrayList<Integer> MeetingIdsShouldFail = new ArrayList<>();


        MeetingIdsShouldPass.add(2);// expected: pass



        MeetingIdsShouldFail.add(0);// expected: fail, invalid
        MeetingIdsShouldFail.add(-1);// expected: fail, invalid
        MeetingIdsShouldFail.add(5);// expected: fail, over maximum
        MeetingIdsShouldFail.add(5);// expected: fail, over maximum
        MeetingIdsShouldFail.add(1111111111);// expected: fail, over maximum
        MeetingIdsShouldFail.add(-1111111111);// expected: fail, over maximum

        


      mv.perform(post("/create-meet").param("meetingName", "my-meetinng").param("meetingDescription", "my-meetingn")
      .param("adminUserId", "1")).andExpect(redirectedUrl("/view-meet?meet_id=2"));
        
        
        var meet2 = sc.GetMeeting(2);
        assertEquals(meet2.GetMeetingName() , "my-meetinng");
                assertEquals(meet2.GetMeetingDescription() , "my-meetingn");
                assertEquals(meet2.GetAdminUserId(), 1);
                                assertFalse(meet2.GetAdminUserId() != 1);
        for (Integer s: MeetingIdsShouldPass){
    


      mv.perform(post("/view-meet").param("userName", "james").param("meetingId", Integer.toString(s)).param("action", "user")
      ).andExpect(redirectedUrl("/view-meet?meet_id=2"));
        
        
        var user =sc.GetUsers().stream().filter(m -> (m.GetMeetingId() == 2 && m.GetUserName().equals("james"))).findFirst().orElse(null);

        assertEquals("james", user.GetUserName() );
    }

    
 for (Integer s: MeetingIdsShouldFail){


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


        UserIdsShouldPass.add(4);// expected: pass



        UserIdsShouldFail.add(0);// expected: fail, invalid
        UserIdsShouldFail.add(-1);// expected: fail, invalid
        UserIdsShouldFail.add(5);// expected: fail, over maximum
        UserIdsShouldFail.add(5);// expected: fail, over maximum
        UserIdsShouldFail.add(1111111111);// expected: fail, over maximum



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





        TimeShouldPass.add(new TimeHelper("00:30", "01:00")); // expected: pass



        TimeShouldFail.add(new TimeHelper(null, null)); // expected: fail
        TimeShouldFail.add(new TimeHelper(null, "01:00")); // expected: fail
        TimeShouldFail.add(new TimeHelper("10:00", "01:00")); // expected: fail
        TimeShouldFail.add(new TimeHelper("10:00", "10:00")); // expected: fail



        ArrayList<Integer> MeetingIdsShouldPass = new ArrayList<>();
        ArrayList<Integer> MeetingIdsShouldFail = new ArrayList<>();


        MeetingIdsShouldPass.add(2);// expected: pass



        MeetingIdsShouldFail.add(0);// expected: fail, invalid
        MeetingIdsShouldFail.add(-1);// expected: fail, invalid
        MeetingIdsShouldFail.add(5);// expected: fail, over maximum
        MeetingIdsShouldFail.add(5);// expected: fail, over maximum
        MeetingIdsShouldFail.add(1111111111);// expected: fail, over maximum
        MeetingIdsShouldFail.add(-1111111111);// expected: fail, over maximum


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





        TimeShouldPass.add(new TimeHelper("00:30", "01:00")); // expected: pass



        TimeShouldFail.add(new TimeHelper(null, null)); // expected: fail
        TimeShouldFail.add(new TimeHelper(null, "01:00")); // expected: fail
        TimeShouldFail.add(new TimeHelper("10:00", "01:00")); // expected: fail
        TimeShouldFail.add(new TimeHelper("10:00", "10:00")); // expected: fail



        ArrayList<Integer> UserIdsShouldPass = new ArrayList<>();
        ArrayList<Integer> UserIdsShouldFail = new ArrayList<>();


        UserIdsShouldPass.add(1);// expected: pass



        UserIdsShouldFail.add(0);// expected: fail, invalid
        UserIdsShouldFail.add(-1);// expected: fail, invalid
        UserIdsShouldFail.add(5);// expected: fail, over maximum
        UserIdsShouldFail.add(5);// expected: fail, over maximum
        UserIdsShouldFail.add(1111111111);// expected: fail, over maximum
        UserIdsShouldFail.add(-1111111111);// expected: fail, over maximum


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


        AvailibilityIdsShouldPass.add(4);// expected: pass



        AvailibilityIdsShouldFail.add(0);// expected: fail, invalid
        AvailibilityIdsShouldFail.add(-1);// expected: fail, invalid
        AvailibilityIdsShouldFail.add(100);// expected: fail, over maximum
        AvailibilityIdsShouldFail.add(1111111111);// expected: fail, over maximum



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




}


