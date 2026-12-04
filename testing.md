# Overview

For this project, we will complete the following:

- Boundary Value Analysis, Equivalence class testing, Decision Table, State Transition Testing,, Decision Table Testing, Use Case Testing.
- As well, Integration testing, Path Testing, Data Flow, testing will be considered for a subset of the application.

These results can be see in .md files within the repository.

## Business Rules

The following inputs are given to various functions:

## Equivalence Test Requirements

_by james_

We will consider weak robust, the industry standard for Equivalence testing.
This means we will consider the invalid values, with single fault assumption.

### AddUser:

For adding a user to the database:

- `user_name` is an element of all characters, [a,z], [0,9], [!,?]
- `user_name != null and user_name.length < 59 and user_name != String.empty and user_name != " "`
- `meet_id -> [1, infinity)` where `user_id` refers to a user in the database

Thus, we will consider the following groups for testing. `<59` character username, `>59` character user name, mixed character username, numeric user name, empty string username, whitespace username, nominal alphabetic username, null username

### KickUser:

- `user_id -> [1, infinity)` where `user_id` refers to a user in the database

Thus we will consider: user_id =0, user_id =-1, user_id not in database, and nominal user_id in database.

### AddMeeting:

- `meeting_name` is an element of all characters, [a,z], [0,9], [!,?]
- `meeting_name != null and meeting_name.length < 100 and meeting_name != String.empty and meeting_name != " "`
- `meeting_description` is an element of all characters, [a,z], [0,9], [!,?]
- `meeting_description != null and meeting_descriptione.length < 150 and meeting_description != String.empty and meeting_description != " "`

Thus, we will consider the following groups for testing.

- for name `<100` character name, `>100` character name, mixed character username, numeric user name, empty string name, whitespace name, nominal alphabetic name, null name
- for description: `<150` character description, `>150` character description, mixed character description, numeric user description, empty string description, whitespace description, nominal alphabetic username, null description

### AddAvailability:

- `user_id -> [1, infinity)` where `user_id` refers to a user in the database
- `(startTime,endTime) -> a time ( ["00:00", "23:59"] , ["00:00", "23:59"] ), startTime < endTime,  startTime != endTime,  startTime.minutes % 15 == 0, endTime.minutes % 15 == 0, startTime != null, endTime != null`

Thus we will consider:

For startTime and endTime, we will consider times where they are equals i.e 10:00, 10:00, null times (00:30,null), (null,01:00), (null,null), time where endTime is before start Time (10:00,01:00), nominal time (00:30,01:00), and times where they are not on 15 minute intervals (10:01,10:15), (10:00,10:16). These are representatives of their group.

For user_id =0, user_id =-1, user_id not in database, and nominal username in database.

### RemoveAvailability:

- `availability_id -> [1, infinity)` where `availability_id` refers to a user in the database

Thus we will consider: availability_id =0, availability_id =-1, availability_id not in database, and nominal availability_id in database.

### AddBooking:

- `meet_id -> [1, infinity)` where `user_id` refers to a user in the database
- `(startTime,endTime) -> time ( ["00:00", "23:59"] , ["00:00", "23:59"] ), startTime < endTime,  startTime != endTime,  startTime.minutes % 15 == 0, endTime.minutes % 15 == 0 startTime != null, endTime != null`

Thus we will consider: meet_id =0, meet_id =-1, meet_id not in database, and nominal meet_id in database.

For startTime and endTime, we will consider times where they are equals i.e 10:00, 10:00, null times (00:30,null), (null,01:00), (null,null), time where endTime is before start Time (10:00,01:00), nominal time (00:30,01:00), and times where they are not on 15 minute intervals (10:01,10:15), (10:00,10:16). These are representatives of their group.

### RemoveBooking:

- `booking_id -> [1, infinity)` where `booking_id` refers to a user in the database

Thus we will consider: book_id =0, book_id =-1, book_id not in database, and nominal book_id in database.

Test case with these groups we are considering are written in [EquivalenceTestResults.md](EquivalenceTestResults.md)

## State Transistion Test Requirements

_by james_

<img width="1372" height="1075" alt="transistionsawdawd" src="https://github.com/user-attachments/assets/233ef276-ce07-4fbd-bf2a-579f178def69" />

**Test Requirements:** Cover all valid states and transitions in one MockMvc test, and some invalid transistions.

See state transistion chart in [StateTransistionTesting.md](StateTransistionTesting.md), and see TestCases in [StateTestCases.md](StateTestCases.md). Our test requirement is to cover all of the following transistions:

| Current State | Preconditions | Event/Trigger | NextState | Pass |
| --- | --- | --- | --- | --- |
| Index | none | select create-meet | create-meet | y |
| Index | meeting id exists | enter meeting id | view-meet | y |
| create-meet | none | press back button | index | y |
| create-meet | none | enter meeting name, description, submit form | view-meet | y |
| view-meet | meeting id exists | submit user form | add user | y |
| view-meet | meeting id exists | submit booking form | add booking | y |
| view-meet | meeting id exists | submit availability form | add availability | y |
| view-meet | meeting id exists, availability exists | availability  remove selected | remove availability | y |
| view-meet | meeting id exists, user exists | user  remove select | remove user | y |
| remove user | meeting id exists | return | view-meet | y |
| add user | meeting id exists | return | view-meet | y |
| add booking | meeting id exists | return | view-meet | y |
| add availability | meeting id exists | return | view-meet | y |
| remove availability | meeting id exists | return | view-meet | y |

In [StateTestCases.md](StateTestCases.md), steps were followed in one MockMvc instance and sequentially, in program it is [StateTransistionTest.java](demo/src/test/java/com/example/demo/StateTransistionTest.java)

## Boundary Value Analysis Test Requirements

We use MockMvc with a temporary SQLite database to test values around the meeting ID and end time boundaries. The other inputs are kept valid.

### ViewMeeting

For `meet_id`, test `-1`, `0`, and `1`. IDs `-1` and `0` return the error view. ID `1` opens the meeting from the sample data.

### AddAvailability and AddBooking

Use `startTime = 10:00` for both tests. For the 15-minute rule, try `10:14`, `10:15`, and `10:16` as the end time. Only `10:15` is accepted.

For the `startTime < endTime` rule, try `09:45`, `10:00`, and `10:15` as the end time. Only `10:15` is accepted.

Accepted submissions redirect to the meeting and save a record. Rejected submissions return the error view and leave the record count unchanged.

Test cases are written in [BoundaryValueTest.java](demo/src/test/java/com/example/demo/BoundaryValueTest.java).

## Integration Test Requirements

We test `index_controller`, `meeting_data_repository`, and `site_context` together using a temporary SQLite database.

### Controller and database

Use MockMvc to create a meeting, add a participant, submit availability, and make a booking. Check that each request redirects to the correct meeting and that the submitted data is saved. When removing a participant or an availability entry, check that the record is deleted and the request redirects to the meeting.

Test cases are written in [ControllerTest.java](demo/src/test/java/com/example/demo/ControllerTest.java).

### Repository and database

Give two users availability of `09:00–11:00` and `09:15–09:45` on Monday and Thursday. Expect the shared available times `09:15–09:30` and `09:30–09:45` on both days.

Book Thursday `09:30–09:45` and check that only that slot is removed from the available times. In a separate case, add a third user who has yet to submit availability and expect an empty list.

Test cases are written in [MeetingDataRepositoryTests.java](demo/src/test/java/com/example/demo/MeetingDataRepositoryTests.java).

## Decision Table Test Requirements

We use 27 rules to test combinations of request types and validation conditions. In the [decision table](DecisionTable.csv), `T` and `F` mean true and false, `-` means the condition does not apply, and `X` marks an expected action.

| Operation | Rules | Conditions tested |
| --- | --- | --- |
| Create a meeting | `R01`, `R09–R10` | Whether the meeting name and description are nonblank. |
| Join a meeting | `R02`, `R11–R12` | Whether the meeting exists and the participant name is nonblank. |
| Add availability | `R03`, `R13–R16`, `R25` | Whether the participant exists and both times are present, in order, and on 15-minute increments. |
| Open a meeting | `R04`, `R23–R24` | Whether the meeting ID is numeric and identifies an existing meeting. |
| Add a booking | `R05`, `R17–R20`, `R26` | Whether the meeting exists and both times are present, in order, and on 15-minute increments. |
| Remove a participant | `R06`, `R08` | Whether the participant exists. |
| Remove availability | `R07`, `R21–R22`, `R27` | Whether the availability entry and participant exist. |

Each rule runs through MockMvc with a temporary SQLite database. The tests check the expected page, redirect, or error message and the relevant database changes. Rules `R25–R27` check which error is returned when two conditions fail.

Test cases are written in [DecisionTableTest.java](demo/src/test/java/com/example/demo/DecisionTableTest.java).

## Path Testing, Data Flow

_by james_

### Control Flow

<img width="1372" height="1075" alt="awdawd" src="https://github.com/user-attachments/assets/798f53d9-518b-40dd-a808-32b4b1640320" />

### Data Flow

<img width="1372" height="1075" alt="awdawd - Copy" src="https://github.com/user-attachments/assets/ec95b876-2322-43d0-a787-88ea52f1d5ed" />

### For this function:

```java
@PostMapping("create-meet")
public String createMeeting( @ModelAttribute   meeting meet, Model model) {

    //if meet is null, return error view
    if (meet == null){
         model.addAttribute("error", "No such meeting");
        return "error";
    }
    //if name is null or blank return error view
    if (meet.GetMeetingName() == null || meet.GetMeetingName().isBlank()){
        model.addAttribute("error", "Name may not be null");
        return "error";
    }
    //if description is null or blank return error view
        if (meet.GetMeetingDescription() == null || meet.GetMeetingDescription().isBlank()){
        model.addAttribute("error", "Description may not be null");
        return "error";
    }
    //if name is too long return error view
    if (meet.GetMeetingName().length() > 100){


                model.addAttribute("error", "Name may not exceed 59 characters");
        return "error";

    }

    //if desc is null or blank return error view
    if (meet.GetMeetingDescription().length() > 150){


                model.addAttribute("error", "Name may not exceed 59 characters");
        return "error";

    }
    //set admin user to 1
        meet.setAdminUserId(1);
        //return
     return "redirect:/view-meet?meet_id="+mdr.CreateMeeting(meet.GetMeetingName(), meet.GetMeetingDescription(),meet.GetAdminUserId());


}
```

In [PathTest.java](demo/src/test/java/com/example/demo/PathTest.java), we implement prime paths: {1,2}, {1,3,5}, {1,3,4,7}, {1,3,4,6,9}, {1,3,4,6,7,8,11} {1,3,4,6,8,10} with all passing

Results shown here and also seen in [PathTestCases.md](PathTestCases.md), which covers all test in [PathTest.java](demo/src/test/java/com/example/demo/PathTest.java)

| id | Path | Purpose | Expectation | Outcome | Pass |
| --- | --- | --- | --- | --- | --- |
| 1 | 1,2 | null meeting | post error page | post error page | y |
| 2 | 1,3,5 | null name | post error page | post error page | y |
| 3 | 1,3,4,7 | null description | post error page | post error page | y |
| 4 | 1,3,4,6,9 | description too long | post error page | post error page | y |
| 5 | 1,3,4,6,8,11 | name too long | post error page | post error page | y |
| 6 | 1,3,4,6,8,10 | valid name and description | redirect to view meet, meeting created | redirect to view meet, meeting created | y |

## Use Case Test Requirements

Run the main scenario and the extension in the browser, starting with a fresh meeting each time.

**A** Actor (organizer or participant). **S** System.

### Use Case #1 - Schedule a group meeting

#### Main Success Scenario

| Step | Description |
| --- | --- |
| 1 | **A** The organizer creates a meeting. |
| 2 | **S** Opens the new meeting page. |
| 3 | **A** The organizer shares the meeting link, and two participants join. |
| 4 | **S** Shows both participants on the meeting page. |
| 5 | **A** The first participant submits Monday availability from `09:00–11:00`. The second submits `09:15–09:45`. |
| 6 | **S** Shows Monday slots `09:15–09:30` and `09:30–09:45` under Common Available Times. |
| 7 | **A** The organizer books Monday `09:30–09:45` and reloads the page. |
| 8 | **S** Shows the booking and only `09:15–09:30` under Common Available Times. |

**Actual result** Pending. **Pass/Fail** Pending.

#### Extensions

| Step | Description |
| --- | --- |
| 6a (Use Case #2) | Only the first participant has submitted availability.<br>**S** Shows “No common available times.”<br>**A** The second participant submits Monday availability from `09:15–09:45`.<br>**S** Resumes at step 6 and shows both Monday slots. |

**Actual result** Pending. **Pass/Fail** Pending.
