|id | Path | Purpose | Expectation | Outcome  | Pass | 
|---|--------|-------| ------|-------------- |----|
|1 | 1,2 | null meeting | post error page  | post error page  |y |
|2 | 1,3,5 | null name | post error page  | post error page  |y |
|3 | 1,3,4,7 | null description| post error page  | post error page  |y |
|4 | 1,3,4,6,9 | description too long | post error page  | post error page  |y |
|5 | 1,3,4,6,8,11 | name too long | post error page  | post error page  |y |
|6 | 1,3,4,6,8,10 | valid name and description| redirect to view meet, meeting created  | redirect to view meet, meeting created  |y |



