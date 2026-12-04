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
public class PathTest {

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
    void TestCreateMeetinngOk() throws Exception{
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
     * Tests a meeting creation on /create-meet using mockMVC posting
     * null name
     * @throws Exception
     */
    @Test 
    void TestCreateMeetingNullname() throws Exception{
      //create meeting
      //null name
      mv.perform(post("/create-meet").param("meetingDescription", "my-meetingn")
      .param("adminUserId", "1")).andExpect(view().name("error"));
        
  


    }

    /**
     * Tests a null meeting creation on /create-meet using mockMVC posting
     * @throws Exception
     */
    @Test 
    void TestCreateMeetingNullMeet() throws Exception{
      //create meeting
      //null meeting
      mv.perform(post("/create-meet")
      ).andExpect(view().name("error"));
        
  


    }


    /**
     * Tests a  meeting creation on /create-meet using mockMVC posting
     * 
     * @throws Exception
     */
    @Test 
    void TestCreateMeetingNullDesc() throws Exception{
      //create meeting
      //null description
      mv.perform(post("/create-meet").param("meetingName", "my-meetinng")
      .param("adminUserId", "1")).andExpect(view().name("error"));
        
  


    }


    /**
     * Tests a  meeting creation on /create-meet using mockMVC posting
     * 
     * @throws Exception
     */
    @Test 
    void TestCreateMeetingToolongName() throws Exception{
      //create meeting
      //name too long 
      mv.perform(post("/create-meet").param("meetingName", "11111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111")
      .param("adminUserId", "1")).andExpect(view().name("error"));
        
  


    }

    /**
     * Tests a  meeting creation on /create-meet using mockMVC posting
     * 
     * @throws Exception
     */
    @Test 
    void TestCreateMeetingToolongDesc() throws Exception{
      //create meeting
      //description too long 
      mv.perform(post("/create-meet").param("meetingName", "my-meetinng").param("meetingDescription", "11111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111")
      .param("adminUserId", "1")).andExpect(view().name("error"));
        
  


    }

}