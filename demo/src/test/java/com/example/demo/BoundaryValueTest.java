package com.example.demo;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

class BoundaryValueTest {
    private static final String ORDER_ERROR = "End time may not be before start Time";
    private static final String INCREMENT_ERROR = "End time and start time must be an increment of 15 min";

    @TempDir
    Path tempDir;

    private site_context sc;
    private MockMvc mv;
    private meeting_data_repository mdr;
    private index_controller ic;

    @BeforeEach
    void setUp() {
        sc = new site_context("jdbc:sqlite:" + tempDir.resolve("schedule.db"));
        sc.AddSampleData();

        mdr = new meeting_data_repository(sc =new site_context("jdbc:sqlite:" + tempDir.resolve("schedule.db")));


        ic = new index_controller(mdr);
        mv = MockMvcBuilders.standaloneSetup(ic)
                .setViewResolvers(new InternalResourceViewResolver("/templates/", ".html"))
                .build();
    }

    /**
     * Tests that /view-meet rejects negative and zero IDs and opens meeting 1.
     * @throws Exception if a MockMvc request fails
     */
    @Test
    void smallestMeetingId() throws Exception {
        checkMeetingView("-1", "error");
        checkMeetingView("0", "error");
        checkMeetingView("1", "view-meet");
    }

    /**
     * Tests end times just before, on, and after 10:15 for availability and bookings.
     * @throws Exception if a MockMvc request fails
     */
    @Test
    void endTimeMustBeOnQuarterHour() throws Exception {
        checkAvailabilityEnd("10:14", INCREMENT_ERROR);
        checkAvailabilityEnd("10:15", null);
        checkAvailabilityEnd("10:16", INCREMENT_ERROR);

        checkBookingEnd("10:14", INCREMENT_ERROR);
        checkBookingEnd("10:15", null);
        checkBookingEnd("10:16", INCREMENT_ERROR);
    }

    /**
     * Tests quarter-hour end times before, at, and after the 10:00 start.
     * @throws Exception if a MockMvc request fails
     */
    @Test
    void endTimeMustBeAfterStart() throws Exception {
        checkAvailabilityEnd("09:45", ORDER_ERROR);
        checkAvailabilityEnd("10:00", ORDER_ERROR);
        checkAvailabilityEnd("10:15", null);

        checkBookingEnd("09:45", ORDER_ERROR);
        checkBookingEnd("10:00", ORDER_ERROR);
        checkBookingEnd("10:15", null);
    }

    private void checkMeetingView(String meetingId, String expectedView) throws Exception {
        mv.perform(get("/view-meet").param("meet_id", meetingId))
                .andExpect(status().isOk())
                .andExpect(view().name(expectedView));
    }

    private void checkAvailabilityEnd(String endTime, String expectedError) throws Exception {
        int previousCount = sc.GetAvailabilityFromUserId(1).size();
        ResultActions response = mv.perform(post("/view-meet").param("userId", "1")
                .param("weekDay", "Thursday").param("repeating", "1")
                .param("startTime", "10:00").param("endTime", endTime));

        expectTimeResponse(response, expectedError);
        assertEquals(previousCount + (expectedError == null ? 1 : 0), sc.GetAvailabilityFromUserId(1).size());
    }

    private void checkBookingEnd(String endTime, String expectedError) throws Exception {
        int previousCount = sc.GetBookingFromMeeting(1).size();
        ResultActions response = mv.perform(post("/view-meet").param("action", "book").param("meetingId", "1")
                .param("weekDay", "Thursday").param("startTime", "10:00").param("endTime", endTime));

        expectTimeResponse(response, expectedError);
        assertEquals(previousCount + (expectedError == null ? 1 : 0), sc.GetBookingFromMeeting(1).size());
    }

    private static void expectTimeResponse(ResultActions response, String expectedError) throws Exception {
        if (expectedError == null) {
            response.andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/view-meet?meet_id=1"));
        } else {
            response.andExpect(status().isOk())
                    .andExpect(view().name("error"))
                    .andExpect(model().attribute("error", expectedError));
        }
    }
}
