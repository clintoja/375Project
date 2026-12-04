| Current State | Preconditions | Event/Trigger| NextState  | Pass | 
|--------|-------| ------|-------------- |----|
| Index | none | select create-meet | create-meet | y | 
| Index | meeting id exists | enter meeting id| view-meet | y | 
| create-meet | none | press back button | index | y | 
| create-meet | none | enter meeting name, description, submit form | view-meet | y | 
| view-meet | meeting id exists |  submit user form | add user | y | 
| view-meet | meeting id exists |  submit booking form | add booking | y | 
| view-meet | meeting id exists |  submit availability form | add availability | y | 
| view-meet | meeting id exists, availability exists |   availability  remove selected | remove availability | y | 
| view-meet | meeting id exists, user exists |   user  remove select | remove user | y | 
| remove user  | meeting id exists | return | view-meet  | y | 
| add user | meeting id exists | return | view-meet  | y | 
| add booking | meeting id exists | return | view-meet  | y | 
| add availability | meeting id exists | return | view-meet  | y | 
| remove availability  | meeting id exists | return | view-meet  | y | 



