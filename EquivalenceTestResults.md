| Test ID | Function | Params             |          Purpose    | Expected Outcome | Actual Outcome | Pass | 
| -- |--|--------------------- | ----------------- | ----------------- | -------------- | ---- |
| 1 | AddUser | user_name= "    ", meeting_id = 7| test whitespace user_name with proper meeting id | post to error | post to error | y |
| 2 | AddUser |  user_name= "" meeting_id = 8 | test empty string user_name with proper meeting id | post to error | post to error | y |
| 3 | AddUser |  user_name= null meeting_id = 9| test null user_name with proper meeting id | post to error | post to error | y |
| 4 | AddUser |  user_name= "'''''''" meeting_id = 3| test strange character user_name with proper meeting id | accept | accept | y |
| 5| AddUser |  user_name=" james1" meeting_id = 4| test mixed character user_name with proper meeting id | accept | accept | y |
| 6 | AddUser |  user_name="james" meeting_id = 5| test nominal user_name with proper meeting id | accept | accept | y |
| 7 | AddUser |  user_name= "1" meeting_id = 6| test integer user_name with proper meeting id | accept | accept | y |
| 8 | AddUser |  user_name= "james" meeting_id = 2| test normal user_name with proper meeting id | accept | accept | y |
| 9 | AddUser |  user_name= "james" meeting_id = 0| test integer user_name with invalid meeting id | post to error | post to error | y |
| 10 | AddUser |  user_name= "james" meeting_id = -1| test integer user_name with negative meeting id | post to error | post to error | y |
| 11 | AddUser |  user_name= "james" meeting_id = 5| test integer user_name with meeting id which does not refer to a meeting yet | post to error | post to error | y |
| 12 | KickUser |  user_id = 4 | valid user_id | accept | accept | y |
| 13 | KickUser |  user_id = 0 | invalid user_id |  post to error | post to error | y |
| 14 | KickUser |  user_id = -1 | negative user_id |  post to error | post to error | y |
| 15 | KickUser |  user_id = 5 |  user_id does not refer to user |  post to error | post to error | y |
| 16 | AddBooking |  startTime = "00:30", endTime = "01:00", meet_id =3 | valid time with valid meet_id | accept | accept | y |
| 17 | AddBooking |  startTime = null, endTime = null, meet_id =4 | null times with valid meet_id |  post to error | post to error | y |
| 18 | AddBooking |  startTime = null, endTime = "01:00", meet_id =5 | null startTime with valid meet_id and valid endTime |  post to error | post to error | y |
| 19 | AddBooking |  startTime = "00:30", endTime = null, meet_id =6 | null endTime with valid meet_id and valid startTime |  post to error | post to error | y |
| 20 | AddBooking |  startTime = "10:00", endTime = "01:00", meet_id =7 |  startTime > endTime with valid meet_id |  post to error | post to error | y |
| 21 | AddBooking |  startTime = "10:00", endTime = "10:00", meet_id =8 |  startTime = endTime with valid meet_id |  post to error | post to error | y |
| 22 | AddBooking |  startTime = "10:01", endTime = "10:15", meet_id =9 |  startTime not in increment of 15 min, valid endTime with valid meet_id |  post to error | post to error | y |
| 23 | AddBooking |  startTime = "10:00", endTime = "10:16", meet_id =10 |  endTime not in increment of 15 min, valid startTime with valid meet_id |  post to error | post to error | y |
| 24 | AddBooking |  startTime = "00:30", endTime = "00:45", meet_id 2|  valid endTime valid startTime with valid meet_id |   accept | accept | y |
| 25 | AddBooking |  startTime = "00:30", endTime = "00:45", meet_id 0|  valid endTime valid startTime with invalid meet_id |   post to error | post to error | y |
| 26 | AddBooking |  startTime = "00:30", endTime = "00:45", meet_id -1|  valid endTime valid startTime with negative meet_id |   post to error | post to error | y |
| 27 | AddBooking |  startTime = "00:30", endTime = "00:45", meet_id 5|  valid endTime valid startTime with meet_id that does not refer to a meeting yet |   post to error | post to error | y |
| 28 | AddAvailability |  startTime = "00:30", endTime = "01:00", meet_id =3 | valid time with valid user_id | accept | accept | y |
| 29 | AddAvailability |  startTime = null, endTime = null, meet_id =4 | null times with valid user_id |  post to error | post to error | y |
| 30 | AddAvailability |  startTime = null, endTime = "01:00", meet_id =5 | null startTime with valid user_id and valid endTime |  post to error | post to error | y |
| 31 | AddAvailability |  startTime = "00:30", endTime = null, meet_id =6 | null endTime with valid meet_id and valid startTime |  post to error | post to error | y |
| 32 | AddAvailability |  startTime = "10:00", endTime = "01:00", meet_id =7 |  startTime > endTime with valid user_id |  post to error | post to error | y |
| 33 | AddAvailability |  startTime = "10:00", endTime = "10:00", meet_id =8 |  startTime = endTime with valid user_id |  post to error | post to error | y |
| 34 | AddAvailability |  startTime = "10:01", endTime = "10:15", meet_id =9 |  startTime not in increment of 15 min, valid endTime with valid user_id |  post to error | post to error | y |
| 35 | AddAvailability |  startTime = "10:00", endTime = "10:16", meet_id =10 |  endTime not in increment of 15 min, valid startTime with valid user_id |  post to error | post to error | y |
| 36 | AddAvailability |  startTime = "00:30", endTime = "00:45", meet_id 2|  valid endTime valid startTime with valid user_id |  accept | accept | y |
| 37 | AddAvailability |  startTime = "00:30", endTime = "00:45", meet_id 0|  valid endTime valid startTime with invalid user_id |   post to error | post to error | y |
| 38 | AddAvailability |  startTime = "00:30", endTime = "00:45", meet_id -1|  valid endTime valid startTime with negative user_id |   post to error | post to error | y |
| 39 | AddAvailability |  startTime = "00:30", endTime = "00:45", meet_id 5|  valid endTime valid startTime with user_id that does not refer to a user yet |   post to error | post to error | y |
| 40 | KickUser |  availability_id = 4 | valid user_id | accept | accept | y |
| 41 | KickUser |  availability_id = 0 | invalid availability_id |  post to error | post to error | y |
| 42 | KickUser |  availability_id = -1 | negative availability_id |  post to error | post to error | y |
| 43 | KickUser |  availability_id = 10 |  availability_id does not refer to availability |  post to error | post to error | y |


