|id | Current State | Preconditions | Event/Trigger| NextState  | ExpectNextState | Pass | 
|---|--------|-------| ------|-------------- |----|---|
|1|index |none|  enter meeting id |view-meet |view-meet | y |
|2|view-meet | meeting id exists | press back button|index |index | y |
|3|index  | meeting id exists | select create-meet |create-meet |create-meet | y |
|4|create-meet   | meeting id exists | enter meeting description, enter meeting name | view meet | view meet | y |
|5|view-meet   | meeting id exists | user form submitted | add-user |add-user | y |
|6| add-user   | meeting id exists | return | view-meet |view-meet | y |
|7| view-meet  | meeting id exists | booking form submitted | add-booking |add-booking | y |
|8 | add-booking   | meeting id exists | return | view-meet |view-meet | y |
|9| view-meet | meeting id exists, user exists | user to remove selected | remove user |remove user | y |
|10| remove user | meeting id exists, user exists | return | view-meet |view-meet | y |
|11| view-meet  | meeting id exists, user exists | availability form submitted | add-availability |add-availability | y |
|12 | add-availability    | meeting id exists,user exists | return | view-meet |view-meet | y |
|13 | view-meet  | meeting id exists, user exists | availability to remove selected | remove-availability |remove-availability | y |
|14 | remove-availability  | meeting id exists, user exists | return | view-meet  |view-meet  | y |
|15 | view-meet | meeting id exists, user exists | Create a meeting (invalid) | view-meet  | view-meet  | y |
|16 | view-meet | meeting id exists, user exists | bad request, remains in view-meet | view-meet  | view-meet  | y |





