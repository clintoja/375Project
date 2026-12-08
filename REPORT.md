**1 Introduction**

*The design is for Group Leader, a meeting planning website designed to facilitate easier planning for weekly meetings. It is a low commitment method, requiring no personal information, as we find that requiring such would wind up being more of a hassle than it should be. As part of the design, we decided that the site should act as Group Leader, and as such the design is largely decentralized. In other words, all users should have the same permissions in a given meeting. 
Later in this document we will go over details such as how we got to this point, why we decided to make this project, and how we created it.*

**Presentation**

This link is here on youtube: 

https://www.youtube.com/watch?v=tlRaYz50u5E

**2.1 Problem Statement**

*	For this design project, our group defined the problem to be the process of planning and designing, then creating and thoroughly testing a Model View Controller website using proper industry standard testing practices covered in class. Constraints also apply, which we must consider and follow several of them; these include: Economic factors, Regulatory compliance, Reliability, Sustainability and Environmental Factors, Ethics, and Societal Impacts. Due to the nature of the project, the focus of the project is to gain practical experience using several different testing and validation techniques, including Boundary value testing, Equivalence class testing, Decision tables testing, State transition testing, and Use case testing. As well, two functions must be tested; using Path testing and Data flow. During this process, we will follow the structured engineering design process; such as considering requirements, research, and brainstorming. Including analyzing and iterating on potential functions and prototypes. One important idea we are considering is whether to have accounts, which has a large upside, and some downside to implementing, and our process will prototype and test it. Our approved topic/idea for this project is Group Leader, a scheduling app for groups. Each member adds their schedule and availability, then the program will find common times between them, allowing the group to all pick a preferred time. This has a lot of use cases, including just for friend groups to meet, or even in workplaces, when they would need to schedule a meeting. Our first objective is societal impacts, which is to create this website, which will allow users to easily schedule times for meetings between busy schedules. It should be intuitive, quick, and user should have an easy time inputting their schedules. We also aim to meet regulatory compliance and user security risks, by either finding a solution for a secure log in, or avoiding storing schedule information. For reliability, we aim to take advantage of the testing cycles to ensure reliable and stable user experience. For economic factors, we are hoping to complete the project with spending no money, and if databases are required we will try to host locally, the product will also be free. Delegating work is another area for this project, where we will track which group member contributes individually. During the development cycle, we will document this process thoroughly, including test cases we use, commenting code, and having a public github.





   




**2.2 Design Requirements**
This section has the following three subsctions:

**2.2.1 Functions**
The system will perform the following functions:

   1. **Create and manage user accounts** to allow users to sign in and maintain personal schedules.
   2. **Collect and update weekly availability** through a reusable master schedule or a group-specific schedule.
   3. **Record meeting preferences** and distinguish between available, available if necessary, and unavailable time slots.
   4. **Create and manage events** with a group name, meeting purpose, duration, candidate dates, and permitted meeting hours.
   5. **Generate shareable invitation links** to allow participants to access events and submit availability.
   6. **Track availability submissions** and identify missing responses as unknown.
   7. **Calculate and rank suitable meeting times** based on participant availability and preferences within the event’s scheduling constraints.
   8. **Display group availability** through a heatmap that shows participant availability for each time slot.
   9. **Confirm and display meeting details** after the organizer selects a final meeting time.
   10. **Repeat the scheduling process automatically** at specified intervals for recurring events.

**2.2.2 Objectives**

The objectives of the Group Leader application are as follows: we aim to be useful, intuitive, and quick. Firstly, by our objective being useful, we mean that our website should be providing meaning or practical information that was not available before using our service. This means that, for a team of 20, when each member receives a link they can add their schedule, see how many people out of the total have added theirs, and the current best times for the group to meet. With this information, it is useful to them as they do not have to ask everyone their schedule, they do not have to figure out manually what time fits for everyone, and it can be done asynchronously. Thus, this information is of some value and saves time. The second objective we aim to meet is to be intuitive. What being intuitive to us means, is that the website should be easy to use and add their schedule. The website shows lots of useful information such as: how many people have added their schedule thus far, group name and meeting purpose, and the current best time. I also believe that when the group leader creates the schedule link, he can input the possible time the algorithm will select, so for an office group, it will not schedule the meeting at 2am nor display that time. This adds intuitiveness as the algorithm can do more work for the group, and be able to deliver better information to the group. The third objective we will consider is to be quick, where we aim to allow information to be inputted as fast as possible, we can aim to do this through using buttons over text inputs, design choices, and iterating on design to see what UX tester responds to. As well, considering the entire process is key to being quick, such as from when the first person creates the group, to when everyone receives it. For a lot of people, this could be a longer process, so it is important for it to be easy and fast for each person to enter their schedule. Overall, these objectives combine to produce an easy, intuitive, quick, and useful application that provides value to the user through new information they can use in their daily lives. 


**2.2.3 Constraints**

**Economic Factors** - Our project is free/inexpensive to complete, but must be fully completed by December 3, with a check-in on October 8. This limits our scope by limiting how much time we have to build our project.

**Regulatory Compliance (Security & Access)** - If Group Leader is to have any identifiable or personal information (such as with accounts), it is a high priority to minimize risks of vulnerabilities in the software. 

**Reliability** - We need to ensure that Group Leader is reliable, and that there will not be problems. It should be able to successfully complete all needed functions without issue.

**Sustainability & Environmental Impacts** - Group Leader should be easily sustained without any noticeable footprint. 

**Ethics** - The project must not cross any ethical boundaries. A focus on safety/security should solve any ethical problems with the design, but that does not mean other issues cannot arise and we will plan our project to ensure this is not a problem.

**Societal Impacts** - The project itself is relatively light, when it comes to societal impacts either way. One potential issue is misuse of data the site is given, which we will ensure is not going to happen.

**3.1 Solutions 1 & 2**

   **Design 1:**

   A website that allows for a user to create and send a link to fill out a weekly schedule, which anyone with the link can do without so much as logging in. This schedule allows for various types of options, such as green (good), yellow (complicated), red (not going to work out), and white (indifferent).

   This design is meant to allow for weekly planning, determining what times everyone is free every week in order to more easily make decisions on when works best for everyone. The varied colors are intended to allow for more specific clarification, for example, if you are a student, and you know that next semester you have a class on a time you are currently free, you'd mark it yellow and clarify.

   This design got scrapped early on as it is simply too complex and would be quite difficult to visualize at a glance when combining the schedules into one visual. In this solution, testing is also rather complicated, with so many possible options, which may be a bit out of our current scope.

   **Design 2:**

   Our solution is a schedule website allowing for groups to schedule events and view the best time
for people to meet, when they have complicated schedules. The website needs to be quick,
intuitive, and easy to use. When the user opens the web-page, there should be minimal clutter,
simply presented with two choices: create a meeting, or join one. Joining requires a code from
the admin of the meeting however. When someone creates a meeting, they select the type of
hours the meeting can occur: i.e. evenings, night, business hours, or custom. As well, the number
of people in the meeting, and they are provided a link and code to send to others in the meet.
When joining the meeting, the joiner will provide his availability by selecting the times they are
available. This design slightly differs from solution 1, and is simplified to only be a binary
available or not available. This sends the data to the database, which updates the hosts master
link, where the host can then select a time the group meets. The joiners can then reopen the link
to see the selected official meeting time. There will also be an option to select if this meeting is
weekly, or one time. Once everyone has added their schedule, we may create an algorithm to
suggest the best time. This meets most if not all of our functions, and fits within our constraints
of being ethical and having only positive societal impacts.

   The basic architecture we plan on creating for the site is to host a MVC application which will
pull from a mysql database. On the database, each meet will use a hex code as a primary key,
which will also be the path for the sharable link of the meet. We will store times people are
unavailable in the database, then when combining people’s schedules, we will gray out any block
of time where people are unavailable. Also stored is if this unavailability will be repeated
weekly. Since we could host the website and database locally on our machine, this architecture
solution meets this constraint. In this solution, accounts are not present, so we do not have to
consider regulatory compliance. For reliability, we could see to it with testing, that the program
is reliable.

**3.2 Solution 3**

   **Final Design:**

   Our final solution builds upon Design 2 by introducing user accounts, improved scheduling functionality, and an algorithm to determine the best available meeting times. The website will allow users to create groups, manage their weekly availability, and schedule meetings based on the availability of group members. The goal is to create a system that is intuitive, reliable, and easy to use while addressing the limitations identified in our previous designs.

   One of the main deficiencies of Design 2 was that users would have to enter their availability every time they joined a new meeting. To address this, Design 3 introduces user accounts that allow individuals to save and manage their weekly availability. Users will be able to maintain a master schedule while also adjusting their availability for specific groups or meetings. This reduces repetitive data entry and makes the system more practical for groups that meet regularly.

   Another deficiency of Design 2 was that it relied on the meeting host to manually review everyone's availability and select a meeting time. In Design 3, we will implement a scheduling algorithm that evaluates the availability of all participants and ranks possible meeting times. The algorithm will prioritize times when the greatest number of participants are available, while also considering preferred meeting times when provided. This will allow the host to make an informed decision without having to manually compare individual schedules.

   Design 3 will also improve how recurring meetings are handled. Rather than requiring users to repeatedly create new meetings, the system will support recurring events that automatically reevaluate participant availability for each occurrence. Users will also be able to create one-time events, invite other members, and view confirmed meeting times within their groups

   From a testing perspective, Design 3 provides a more structured and testable solution. The scheduling algorithm can be tested independently using predefined availability datasets to verify that it correctly identifies and ranks meeting times. Unit tests can be used to verify individual functions, such as availability updates, conflict detection, and recurring event calculations. Integration testing can verify that user accounts, groups, events, and the database interact correctly. Finally, usability testing can help determine whether users can easily create meetings, enter their availability, and understand the suggested meeting times.

**3.3.2 Environmental, Societal, Safety, and Economic Considerations:**

**Environmental** - The application and its SQLite database can run on the same machine. For the prototype, this lets us use existing hardware without keeping a separate database server running.

**Societal** - Group members can enter their availability on their own time, which reduces the back-and-forth needed to plan a meeting. The app shows common times so the group can make a decision without comparing each schedule by hand. The group still decides how to handle conflicts when some members have less flexibility.

**Safety** - Participants can join with a name and enter their available times without providing an email address or a reason for being unavailable. Names and weekly availability are visible on the shared meeting page, so forwarding a link beyond the group can expose information about someone's routine.

**Economic** - Running the prototype locally avoids paying for a separate database host. If we made the site available to groups outside the project, we would also need to account for hosting, backups, and the time required to maintain it.


**3.3.3 Test Suite - Test Results and Cases:**

For our project, a list of testing strategies was prescribed by our professor, including: 

-Equivalence Testing,

-Boundary Value Analysis,

-Integration Testing,

-Test-Driven Development,

-Use-Case Testing,

-State Transition Testing,

-Unit Testing,

-Path testing & Data flow for one function,


Where applicable, Junit was prescribed as the testing framework. In kind with this, for Boundary value analysis, equivalence testing, path testing, state transition testing, unit testing, and test driven development we used Junit to automate test execution.


**3.3.4 Limitations:**
The app only suggests times when everyone is available. If there is no common time, the group has to decide on an alternative themselves, even if a time works for most members. The page also displays "No common available times" if someone has joined the meeting but has yet to submit availability. Availability and bookings use 15-minute increments, which limits how precisely users can enter their schedules. The suggestions are listed in 15-minute slots, so the group has to check consecutive slots by hand for a longer meeting. The prototype saves availability separately for each meeting, so participants have to enter it again when they join a new one.

The app stores availability and bookings by day of the week. This works for a typical week, but a participant cannot record a one-time conflict for a specific date. Groups in different time zones also have to agree on a time zone and convert their times before entering them.

The interface supports the main scheduling tasks and is still at the prototype stage. Some testing labels and internal IDs are visible on the meeting page. Clearer labels and a more consistent layout would help new users find where to enter their availability and view suggested times.

The prototype also has limited access controls. If the site were hosted publicly, people who can open a meeting page could make changes to that meeting without signing in.




**4 Team Work**

<img width="845" height="329" alt="Screenshot from 2026-09-17 21-52-37" src="https://github.com/user-attachments/assets/da71ae7c-8874-4e2d-bb96-48019cc10f2e" />



<img width="783" height="392" alt="Screenshot from 2026-10-09 19-31-56" src="https://github.com/user-attachments/assets/fc58121d-be26-4ca7-bec9-f24e417eed4f" />

<img width="811" height="328" alt="Screenshot from 2026-10-09 19-35-27" src="https://github.com/user-attachments/assets/82edd6ba-8667-45c3-abb8-dd8bad1cdf5c" />

<img width="807" height="345" alt="Screenshot from 2026-12-07 22-05-29" src="https://github.com/user-attachments/assets/b076b4d4-84e4-42dc-8745-ec63f8845b7a" />



**5 Project Management** 

*Provide a Gantt chart showing the progress of your work here. Mention all the tasks along with their predecessors. Provide the slack time of each task and identify the critical path.*

<img width="1598" height="679" alt="Screenshot from 2026-12-07 14-43-02" src="https://github.com/user-attachments/assets/643a1b10-d4d4-41b0-a19e-36268beb787d" />

**6 Conclusion and Future Work** 

In conclusion, our team created a weekly scheduling web app that was then strongly tested with several different testing strategies, to create a robust web app. Many different testing strategies were employed to create a test suite for equivalence testing, user testing, integration testing, boundary value analysis, path testing, data flow analysis, and unit testing, which we used for test driven development. Over the course of applying these, several issues with accepting null input or unsafe values, were found and rectified. Particularly, weak robust equivalence testing exposed the majority of the issues in our controllers that would have allowed vulnerabilities. Even just developing the framework for the test suite, allowed us to consider incorrect input domains we had not yet considered. As well, test driven development is not something we had used much in the past, however utilizing it in this project was found to be very useful for properly adding to the repository, as well as ensuring with any addition the artifact does not regress to a broken or incorrect state. With each commit, we would often run all the JUnit tests before pushing. 

The functions we managed to satisfy while satisfying test requirements are: an ability to create a meeting, ability to add and manage users, an ability to add, update, or remove a user’s availability, as well to see the groups availability, to create a booking for an event for said meeting, a link to share for all members of the group, as well the information persists for following weeks. For objectives, we set out to be useful, intuitive, and quick. For usefulness, I believe we did create a useful service, which could be used by large groups to find out which times are available. For this purpose, it does offer a valid service providing meaningful information for users. For being an intuitive service, we did definitely create something with a practical and intuitive user interface, however there was a bit too much information shown on the view meeting page which was not useful information, like user_id. Though I do not believe it was too much of a distraction, overall the user interface was simple but effective. For quickness, the service is incredibly fast, and does not take much set up time at all. Simply the process is to create the meeting, send the link, then each user submits a username and their availability. Overall, I do not think a single improvement could be made for quickness.


In future renditions of our artifact, I believe work could be done to allow the front end to be more natural and intuitive, with log ins systems, however, with our constraints, we simply could not have had a log in system that met both time and security constraints. In that same effect, I believe the user interface could be more intuitive, however with the constraint of time, we had to consider this, and lower our scope for the user interface. Those two places are the only improvements we believe could be made

Overall, our team created a useful, intuitive, and quick web app that was systematically tested with multiple testing approaches learned in class, over the course of the semester. We have each learned a lot about these testing approaches, and have gained new skills through the development course. 



