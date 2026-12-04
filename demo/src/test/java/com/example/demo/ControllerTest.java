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
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
public class ControllerTest {

MockMvc mv;
index_controller ic;
meeting_data_repository mdr;
site_context sc;


    //before each test rebuild database
    @TempDir
    Path tempDir;
    @BeforeEach 
    void init(){
      //new mdr with test db
    mdr = new meeting_data_repository(sc =new site_context("jdbc:sqlite:" + tempDir.resolve("schedule.db")));


    ic = new index_controller(mdr);
      //purge database then add new data
    sc.PurgeDB();
    sc.AddSampleData();
      //build mockmvc
    this.mv = MockMvcBuilders.standaloneSetup(ic).build();
    }
    
    

    

    /**
     * Tests a meeting creation on /create-meet using mockMVC posting
     * @throws Exception
     */
    @Test 
    void TestCreateMeetinng() throws Exception{
      //create meeting
      mv.perform(post("/create-meet").param("meetingName", "my-meetinng").param("meetingDescription", "my-meetingn")
      .param("adminUserId", "1")).andExpect(redirectedUrl("/view-meet?meet_id=2"));
        
        //validate 
        var meet = sc.GetMeeting(2);
        //assert all details matching
        assertEquals(meet.GetMeetingName() , "my-meetinng");
                assertEquals(meet.GetMeetingDescription() , "my-meetingn");
                assertEquals(meet.GetAdminUserId(), 1);
                                assertFalse(meet.GetAdminUserId() != 1);



    }


    /**
     * Tests a availability creation on /view-meet using mockMVC posting
     * @throws Exception
     */
       @Test 
       
    void TestCreateAvailability() throws Exception{


      //create availability on view-meet page
      mv.perform(post("/view-meet").param("userId", "1").param("weekDay", "Tuesday").param("startTime", "00:30").param("endTime", "00:45")
      .param("repeating", "1")).andExpect(redirectedUrl("/view-meet?meet_id=1"));
        
        //validate availabiltiy
        var availabiltiy = sc.GetAvailabilityFromUserId(1).stream().filter(u-> u.GetStartTime().toString().equals("00:30")).findFirst().orElse(null);
        assertEquals("00:45", availabiltiy.GetEndTime().toString() );
    }



    /**
     * Tests a user creation on /view-meet using mockMVC posting
     * @throws Exception
     */
    @Test 
    void TestCreateUser() throws Exception{
      //create a meeting
      mv.perform(post("/create-meet").param("meetingName", "my-meetinng").param("meetingDescription", "my-meetingn")
      .param("adminUserId", "1")).andExpect(redirectedUrl("/view-meet?meet_id=2"));
        
        //validate meeting
        var meet = sc.GetMeeting(2);
        //assert all details matching
        assertEquals(meet.GetMeetingName() , "my-meetinng");
                assertEquals(meet.GetMeetingDescription() , "my-meetingn");
                assertEquals(meet.GetAdminUserId(), 1);
                                assertFalse(meet.GetAdminUserId() != 1);

      //create a user on meeting 2
      mv.perform(post("/view-meet").param("userName", "james4").param("meetingId", "2").param("action", "user")
      ).andExpect(redirectedUrl("/view-meet?meet_id=2"));
        
        
        //validate user
        var user =sc.GetUsers().stream().filter(m -> m.GetMeetingId() == 2).findFirst().orElse(null);
      //assert name matches
        assertEquals("james4", user.GetUserName() );




    }

    /**
     * Tests a booking creation on /view-meet using mockMVC posting
     * @throws Exception
     */
    @Test 
    void TestCreateBook() throws Exception{

      //create a booking on view-meet
      mv.perform(post("/view-meet").param("meetingId", "1").param("weekDay", "Tuesday").param("startTime", "00:30").param("endTime", "00:45")
      .param("action", "book")).andExpect(redirectedUrl("/view-meet?meet_id=1"));
        
        //find the booking from the meeting id and starting time
        var book =sc.GetBookings().stream().filter(m -> (m.GetMeetingId() == 1 && m.GetStartTime().toString().equals("00:30"))).findFirst().orElse(null);
        //assert end time matching
        assertEquals(book.GetEndTime().toString(), "00:45"  );




    }


    /**
     * Tests a deletion of user on /view-meet using mockMVC posting
     * @throws Exception
     */
    @Test 
    void DeleteUserTest() throws Exception {
      //delete the user from view-meet with user_id 2
      mv.perform(post("/view-meet").param("user_id", "2").param("action", "kickuser")
      ).andExpect(redirectedUrl("/view-meet?meet_id=1"));


    //assert that if we try to pull user, it will go null
    assertEquals(null, sc.GetUsers().stream().filter(m -> m.GetUserId() == 2).findFirst().orElse(null));
        


    }
    /**
     * Tests a deletion of availability on /view-meet using mockMVC posting
     * @throws Exception
     */
    @Test 
    void DeleteAvailabilityTest() throws Exception {
      //delete availability on view-meet with id 4
      mv.perform(post("/view-meet").param("userId", "2").param("availabilityId", "4").param("action", "kickavailability")
      ).andExpect(redirectedUrl("/view-meet?meet_id=1"));


      //assert that if we try to pull the availability with id 4, it will be null
      assertEquals(null, sc.GetAvailability().stream().filter(m -> m.GetAvailabilityId() == 4).findFirst().orElse(null));
        


}
}
