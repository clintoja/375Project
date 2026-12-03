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
    void TestCreateMeetinng() throws Exception{
      mv.perform(post("/create-meet").param("meetingName", "my-meetinng").param("meetingDescription", "my-meetingn")
      .param("adminUserId", "1")).andExpect(redirectedUrl("/view-meet?meet_id=2"));
        
        
        var meet = sc.GetMeeting(2);
        assertEquals(meet.GetMeetingName() , "my-meetinng");
                assertEquals(meet.GetMeetingDescription() , "my-meetingn");
                assertEquals(meet.GetAdminUserId(), 1);
                                assertFalse(meet.GetAdminUserId() != 1);



    }


       @Test 
       
    void TestCreateAvailability() throws Exception{



      mv.perform(post("/view-meet").param("userId", "1").param("weekDay", "Tuesday").param("startTime", "00:30").param("endTime", "00:45")
      .param("repeating", "1")).andExpect(redirectedUrl("/view-meet?meet_id=1"));
        
        
        var user = sc.GetAvailabilityFromUserId(1).stream().filter(u-> u.GetStartTime().toString().equals("00:30")).findFirst().orElse(null);
        assertEquals("00:45", user.GetEndTime().toString() );
    }

       @Test 
    void TestCreateUser() throws Exception{
      mv.perform(post("/create-meet").param("meetingName", "my-meetinng").param("meetingDescription", "my-meetingn")
      .param("adminUserId", "1")).andExpect(redirectedUrl("/view-meet?meet_id=2"));
        
        
        var meet = sc.GetMeeting(2);
        assertEquals(meet.GetMeetingName() , "my-meetinng");
                assertEquals(meet.GetMeetingDescription() , "my-meetingn");
                assertEquals(meet.GetAdminUserId(), 1);
                                assertFalse(meet.GetAdminUserId() != 1);


      mv.perform(post("/view-meet").param("userName", "james4").param("meetingId", "2").param("action", "user")
      ).andExpect(redirectedUrl("/view-meet?meet_id=2"));
        
        
     
        var user =sc.GetUsers().stream().filter(m -> m.GetMeetingId() == 2).findFirst().orElse(null);

        assertEquals("james4", user.GetUserName() );




    }


@Test 
void TestCreateBook() throws Exception{

      mv.perform(post("/view-meet").param("meetingId", "1").param("weekDay", "Tuesday").param("startTime", "00:30").param("endTime", "00:45")
      .param("action", "book")).andExpect(redirectedUrl("/view-meet?meet_id=1"));
        
        
        var book =sc.GetBookings().stream().filter(m -> (m.GetMeetingId() == 1 && m.GetStartTime().toString().equals("00:30"))).findFirst().orElse(null);
        assertEquals(book.GetEndTime().toString(), "00:45"  );




    }

@Test 
void DeleteUserTest() throws Exception {

mv.perform(post("/view-meet").param("user_id", "2").param("action", "kickuser")
    ).andExpect(redirectedUrl("/view-meet?meet_id=1"));



    assertEquals(null, sc.GetUsers().stream().filter(m -> m.GetUserId() == 2).findFirst().orElse(null));
        


}

@Test 
void DeleteAvailabilityTest() throws Exception {

mv.perform(post("/view-meet").param("userId", "2").param("availabilityId", "4").param("action", "kickavailability")
    ).andExpect(redirectedUrl("/view-meet?meet_id=1"));



    assertEquals(null, sc.GetAvailability().stream().filter(m -> m.GetAvailabilityId() == 4).findFirst().orElse(null));
        


}
}
