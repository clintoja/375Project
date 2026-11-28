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
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.springframework.util.Assert;




import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;


public class ControllerTest {

MockMvc mv;
index_controller ic;
meeting_data_repository mdr;
site_context sc;
    @BeforeEach 
    void init(){
ic = new index_controller();
mdr = ic.getMdr();
sc = mdr.getSiteContext();
sc.PurgeDB();

sc.AddSampleData();

this.mv = MockMvcBuilders.standaloneSetup(ic).build();
    }
    
    

    


    @Test 
    void TestCreateMeetinng() throws Exception{
      mv.perform(post("/create-meet").param("meetingName", "my-meetinng").param("meetingDescription", "my-meetingn")
      .param("adminUserId", "1")).andExpect(status().isOk());
        
        
        var meet = sc.GetMeeting(2);
        assertEquals(meet.GetMeetingName() , "my-meetinng");
                assertEquals(meet.GetMeetingDescription() , "my-meetingn");
                assertEquals(meet.GetAdminUserId(), 1);
                                assertFalse(meet.GetAdminUserId() != 1);



    }


       @Test 
       @Disabled 
    void TestCreateAvailability() throws Exception{




    }

       @Test 
    void TestCreateUser() throws Exception{
      mv.perform(post("/create-meet").param("meetingName", "my-meetinng").param("meetingDescription", "my-meetingn")
      .param("adminUserId", "1")).andExpect(status().isOk());
        
        
        var meet = sc.GetMeeting(2);
        assertEquals(meet.GetMeetingName() , "my-meetinng");
                assertEquals(meet.GetMeetingDescription() , "my-meetingn");
                assertEquals(meet.GetAdminUserId(), 1);
                                assertFalse(meet.GetAdminUserId() != 1);


      mv.perform(post("/view-meet").param("userName", "james4").param("meetingId", "2")
      ).andExpect(status().isOk());
        
        
        var user = sc.GetUsersFromMeetingId(2).get(0);
        assertEquals("james4", user.GetUserName() );




    }




}
