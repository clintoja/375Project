package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import java.nio.file.Path;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

class DecisionTableTest {
    @TempDir
    Path tempDir;

    private site_context sc;
    private MockMvc mvc;
    private meeting_data_repository mdr;
    private index_controller ic;

    @BeforeEach
    void setUp() {
        sc = new site_context("jdbc:sqlite:" + tempDir.resolve("schedule.db"));
        sc.AddSampleData();

        mdr = new meeting_data_repository(sc =new site_context("jdbc:sqlite:" + tempDir.resolve("schedule.db")));


        ic = new index_controller(mdr);
        mvc = MockMvcBuilders.standaloneSetup(ic)
                .setViewResolvers(new InternalResourceViewResolver("/templates/", ".html"))
                .build();
    }

    @ParameterizedTest(name = "{0} Create meeting")
    @CsvSource({
        // Rule, name, description, meeting count, response
        "R01, Planning session, Plan the next meeting, 2, OK",
        "R09, '', Plan the next meeting, 1, Name may not be null",
        "R10, Planning session, '', 1, Description may not be null"
    })
    void createMeeting(String rule, String name, String description, int expectedCount, String expectedResponse)
            throws Exception {
        submit(post("/create-meet").param("meetingName", name).param("meetingDescription", description),
                expectedResponse, "/view-meet?meet_id=2");

        assertEquals(expectedCount, sc.GetMeetings().size(), rule);
        if ("OK".equals(expectedResponse)) {
            assertEquals(name, sc.GetMeeting(2).GetMeetingName());
            assertEquals(description, sc.GetMeeting(2).GetMeetingDescription());
        }
    }

    @ParameterizedTest(name = "{0} Join meeting")
    @CsvSource({
        // Rule, meeting ID, participant name, participant count, response
        "R02, 1, Taylor, 4, OK",
        "R11, 1, '', 3, No user",
        "R12, 999, Taylor, 3, Null meeting"
    })
    void joinMeeting(String rule, String meetingId, String name, int expectedCount, String expectedResponse)
            throws Exception {
        submit(post("/view-meet").param("action", "user").param("meetingId", meetingId).param("userName", name),
                expectedResponse, "/view-meet?meet_id=1");

        assertEquals(expectedCount, sc.GetUsers().size(), rule);
        if ("OK".equals(expectedResponse)) {
            boolean joined = false;
            for (user participant : sc.GetUsersFromMeetingId(Integer.parseInt(meetingId))) {
                if (name.equals(participant.GetUserName())) {
                    joined = true;
                }
            }
            assertTrue(joined);
        }
    }

    @ParameterizedTest(name = "{0} Add availability")
    @CsvSource({
        // Rule, participant ID, start time, end time, availability count, response
        "R03, 2, 10:00, 10:30, 7, OK",
        "R13, 999, 10:00, 10:30, 6, Null user",
        "R14, 2, 10:00, '', 6, End time or start time may not be null",
        "R15, 2, 10:30, 10:00, 6, End time may not be before start Time",
        "R16, 2, 10:05, 10:30, 6, End time and start time must be an increment of 15 min",
        "R25, 999, 10:30, 10:00, 6, Null user"
    })
    void addAvailability(String rule, String participantId, String start, String end, int expectedCount,
            String expectedResponse) throws Exception {
        submit(post("/view-meet").param("userId", participantId).param("weekDay", "Thursday")
                        .param("startTime", start).param("endTime", end).param("repeating", "1"),
                expectedResponse, "/view-meet?meet_id=1");

        assertEquals(expectedCount, sc.GetAvailability().size(), rule);
        if ("OK".equals(expectedResponse)) {
            boolean saved = false;
            for (availability entry : sc.GetAvailabilityFromUserId(Integer.parseInt(participantId))) {
                if (start.equals(entry.GetStartTime().toString())) {
                    assertEquals(end, entry.GetEndTime().toString());
                    assertEquals("Thursday", entry.GetWeekDay());
                    saved = true;
                }
            }
            assertTrue(saved);
        }
    }

    @ParameterizedTest(name = "{0} Open meeting")
    @CsvSource({
        // Rule, meeting ID, response
        "R04, 1, OK",
        "R23, 999, No such meeting",
        "R24, abc, Incorrect meet_id format"
    })
    void openMeeting(String rule, String meetingId, String expectedResponse) throws Exception {
        ResultActions response = mvc.perform(get("/view-meet").param("meet_id", meetingId));
        if ("OK".equals(expectedResponse)) {
            response.andExpect(status().isOk())
                    .andExpect(view().name("view-meet"))
                    .andExpect(model().attributeExists("meet"));
        } else {
            expectError(response, expectedResponse);
        }

        assertEquals(1, sc.GetMeetings().size(), rule);
    }

    @ParameterizedTest(name = "{0} Add booking")
    @CsvSource({
        // Rule, meeting ID, start time, end time, booking count, response
        "R05, 1, 10:00, 10:30, 2, OK",
        "R17, 999, 10:00, 10:30, 1, Null meeting",
        "R18, 1, 10:00, '', 1, End time or start time may not be null or in wrong format",
        "R19, 1, 10:00, 10:00, 1, End time may not be before start Time",
        "R20, 1, 10:00, 10:35, 1, End time and start time must be an increment of 15 min",
        "R26, 999, 10:00, 10:00, 1, Null meeting"
    })
    void addBooking(String rule, String meetingId, String start, String end, int expectedCount, String expectedResponse)
            throws Exception {
        submit(post("/view-meet").param("action", "book").param("meetingId", meetingId)
                        .param("weekDay", "Thursday").param("startTime", start).param("endTime", end),
                expectedResponse, "/view-meet?meet_id=1");

        assertEquals(expectedCount, sc.GetBookings().size(), rule);
        if ("OK".equals(expectedResponse)) {
            boolean saved = false;
            for (booking entry : sc.GetBookingFromMeeting(Integer.parseInt(meetingId))) {
                if (start.equals(entry.GetStartTime().toString())) {
                    assertEquals(end, entry.GetEndTime().toString());
                    assertEquals("Thursday", entry.GetWeekDay());
                    saved = true;
                }
            }
            assertTrue(saved);
        }
    }

    @ParameterizedTest(name = "{0} Remove participant")
    @CsvSource({
        // Rule, participant ID, participant count, participant 2's availability count, response
        "R06, 2, 2, 0, OK",
        "R08, 999, 3, 2, Null user"
    })
    void removeParticipant(String rule, String participantId, int expectedParticipants, int expectedAvailability,
            String expectedResponse) throws Exception {
        submit(post("/view-meet").param("action", "kickuser").param("user_id", participantId),
                expectedResponse, "/view-meet?meet_id=1");

        assertEquals(expectedParticipants, sc.GetUsers().size(), rule);
        assertEquals(expectedAvailability, sc.GetAvailabilityFromUserId(2).size());
        if ("OK".equals(expectedResponse)) {
            for (user participant : sc.GetUsersFromMeetingId(1)) {
                assertNotEquals(Integer.parseInt(participantId), participant.GetUserId());
            }
        }
    }

    @ParameterizedTest(name = "{0} Remove availability")
    @CsvSource({
        // Rule, availability ID, participant ID, availability count, response
        "R07, 4, 2, 5, OK",
        "R21, 999, 2, 6, Null availability",
        "R22, 4, 999, 6, Null user",
        "R27, 999, 999, 6, Null availability"
    })
    void removeAvailability(String rule, String availabilityId, String participantId, int expectedCount,
            String expectedResponse) throws Exception {
        submit(post("/view-meet").param("action", "kickavailability")
                        .param("availabilityId", availabilityId).param("userId", participantId),
                expectedResponse, "/view-meet?meet_id=1");

        assertEquals(expectedCount, sc.GetAvailability().size(), rule);
        if ("OK".equals(expectedResponse)) {
            assertEquals(1, sc.GetAvailabilityFromUserId(2).size());
            assertEquals(3, sc.GetAvailabilityFromUserId(2).get(0).GetAvailabilityId());
        }
    }

    private void submit(MockHttpServletRequestBuilder request, String expectedResponse, String redirect) throws Exception {
        ResultActions response = mvc.perform(request);
        if ("OK".equals(expectedResponse)) {
            response.andExpect(status().is3xxRedirection()).andExpect(redirectedUrl(redirect));
        } else {
            expectError(response, expectedResponse);
        }
    }

    private void expectError(ResultActions response, String expectedMessage) throws Exception {
        response.andExpect(status().isOk())
                .andExpect(view().name("error"))
                .andExpect(model().attribute("error", expectedMessage));
    }
}
