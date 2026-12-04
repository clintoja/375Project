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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.springframework.util.Assert;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
public class StateTransistionTest {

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
      //purge and repopulate database
    sc.PurgeDB();
    sc.AddSampleData();
    //uses this to build views correctly 
    InternalResourceViewResolver irvr = new InternalResourceViewResolver();
    irvr.setPrefix("/templates/");
    irvr.setPrefix(".html");

this.mv = MockMvcBuilders.standaloneSetup(ic).setViewResolvers(irvr).build();
    }
    
    

    
    /**
     * Tests a state through all the transistions and an invalid one
     * 
     * 
     * 
     * @throws Exception
     */
    @Test 
    void TestStates() throws Exception{



        //index state 
      mv.perform(get("/")).andExpect(status().isOk());
        mv.perform(get("/view-meet").param("meet_id", "1")).andExpect(view().name("view-meet"));



        //index to create-meet state
      mv.perform(get("/")).andExpect(status().isOk());
      mv.perform(get("/create-meet")).andExpect(status().isOk());


      //create a meeting, expect transistion to view-meet
      mv.perform(post("/create-meet").param("meetingName", "my-meetinng").param("meetingDescription", "my-meetingn")
      .param("adminUserId", "1")).andExpect(redirectedUrl("/view-meet?meet_id=2"));
        
        //validation of meeting creation
        var meet = sc.GetMeeting(2);
        assertEquals(meet.GetMeetingName() , "my-meetinng");
                assertEquals(meet.GetMeetingDescription() , "my-meetingn");
                assertEquals(meet.GetAdminUserId(), 1);
                                assertFalse(meet.GetAdminUserId() != 1);



        //adds a user, expect transistion back to view-meet
    mv.perform(post("/view-meet").param("userName", "james4").param("meetingId", "2").param("action", "user")
      ).andExpect(redirectedUrl("/view-meet?meet_id=2"));
        
        
     //validates user adding
        var user =sc.GetUsers().stream().filter(m -> m.GetMeetingId() == 2).findFirst().orElse(null);

        assertEquals("james4", user.GetUserName() );


      //add a booking, expect transistion back to view-meet
      mv.perform(post("/view-meet").param("meetingId", "1").param("weekDay", "Tuesday").param("startTime", "00:30").param("endTime", "00:45")
      .param("action", "book")).andExpect(redirectedUrl("/view-meet?meet_id=1"));
        
        //validate a booking
        var book =sc.GetBookings().stream().filter(m -> (m.GetMeetingId() == 1 && m.GetStartTime().toString().equals("00:30"))).findFirst().orElse(null);
        assertEquals(book.GetEndTime().toString(), "00:45"  );


//kick a user, expect transistion back to view-meet
mv.perform(post("/view-meet").param("user_id", "4").param("action", "kickuser")
    ).andExpect(redirectedUrl("/view-meet?meet_id=2"));


//validate the user removal
    assertEquals(null, sc.GetUsers().stream().filter(m -> m.GetUserId() == 4).findFirst().orElse(null));
        


//add an availability, expect transistion back to view-meet
      mv.perform(post("/view-meet").param("userId", "1").param("weekDay", "Tuesday").param("startTime", "00:30").param("endTime", "00:45")
      .param("repeating", "1")).andExpect(redirectedUrl("/view-meet?meet_id=1"));
        
        //validate the addition
        var ava = sc.GetAvailabilityFromUserId(1).stream().filter(u-> u.GetStartTime().toString().equals("00:30")).findFirst().orElse(null);
        assertEquals("00:45", ava.GetEndTime().toString() );


//remove that availability, expect transistion back to view-meet
mv.perform(post("/view-meet").param("userId", "2").param("availabilityId", "7").param("action", "kickavailability")
    ).andExpect(redirectedUrl("/view-meet?meet_id=1"));


//validate removal
    assertEquals(null, sc.GetAvailability().stream().filter(m -> m.GetAvailabilityId() == 7).findFirst().orElse(null));
        






    //invalid request returns invalid
      mv.perform(post("/view-meet").param("meetingName", "my-meetinng").param("meetingDescription", "my-meetingn")
      .param("adminUserId", "1")).andExpect(status().isBadRequest());



    }


      
}
