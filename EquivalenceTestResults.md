| Test ID | Params             |          Purpose    | Expected Outcome | Actual Outcome | Pass | 
| -- | --------------------- | ----------------- | ----------------- | -------------- | ---- |
|* | for AddUser Function | *| *| * | * |

| 1 | user_name= "    ", meeting_id = 7| test whitespace user_name with proper meeting id | post to error | post to error | y |
| 2 | user_name= "" meeting_id = 8 | test empty string user_name with proper meeting id | post to error | post to error | y |
| 3 | user_name= null meeting_id = 9| test null user_name with proper meeting id | post to error | post to error | y |
| 4 | user_name= "'''''''" meeting_id = 3| test strange character user_name with proper meeting id | accept | accept | y |
| 5| user_name=" james1" meeting_id = 4| test mixed character user_name with proper meeting id | accept | accept | y |
| 6 | user_name="james" meeting_id = 5| test nominal user_name with proper meeting id | accept | accept | y |
| 7 | user_name= "1" meeting_id = 6| test integer user_name with proper meeting id | accept | accept | y |
| 8 | user_name= "james" meeting_id = 2| test normal user_name with proper meeting id | accept | accept | y |
| 9 | user_name= "james" meeting_id = 0| test integer user_name with invalid meeting id | post to error | post to error | y |
| 10 | user_name= "james" meeting_id = -1| test integer user_name with negative meeting id | post to error | post to error | y |
| 11 | user_name= "james" meeting_id = 5| test integer user_name with meeting id which does not refer to a meeting yet | post to error | post to error | y |


