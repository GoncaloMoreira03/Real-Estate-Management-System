# US 009 - To leave a message to the agent to schedule a visit to a property

## 3. Design - User Story Realization 

### 3.1. Rationale

**SSD - Alternative 1 is adopted.**

| Interaction ID                                                                     | Question: Which class is responsible for...         | Answer                   | Justification (with patterns)                                                                      |
|:-----------------------------------------------------------------------------------|:----------------------------------------------------|:-------------------------|:---------------------------------------------------------------------------------------------------|
| Step 1: want to leave a message to the agent to schedule a visit to a property  		 | ...interacting with the client?                     | ScheduleVisitUI          | Pure Fabrication                                                                                   |
| 			  		                                                                            | ...coordinating the US?                             | ScheduleVisitController  | Controller                                                                                         |
| 			  		                                                                            | ...knowing the advertisements lists in the system?  | AdvertisementRepository  | Creator (Rule 1): AdvertisementRepository contains all the advertisements present in the system.   |
|                                                                                    | ...knowing the user using the system?               | UserSession              | IE: cf. A&A component documentation.                                                               |
| 			  		                                                                            | ...knowing the current user email in the system?    | AuthenticationRepository | Creator (Rule 1): AuthenticationRepository contains all the emails present in the system.          |
|                                                                                    | ...knowing the client's name in the system?         | ClientRepository         | Creator (Rule 1): ClientRepository contains all the client's information present in the system.    |
|                                                                                    | ...knowing the client's phone number in the system? | ClientRepository         | Creator (Rule 1): ClientRepository contains all the client's information present in the system.    |
|                                                                                    | ...transforming a set of advertisements?            | AdvertisementMapper      | Low coupling: Mapper is responsible for transforming advertisements into DTOs                      |
|                                                                                    | ...creating the advertisementDto list?              | AdvertisementsListDTO    | AdvertisementsListDTO is responsible for creating a list of advertisementDto objects               |
| Step 2: show the advertisements list and ask to select one  		                     | ...displaying the data? 							                     | ScheduleVisitUI          | Pure Fabrication                                                                                   |
| Step 3: select the advertisement   		                                              | ...saving the inputted data?                        | VisitRequest             | IE: object created in step 1 has its own data.                                                     |
| Step 4: request data (i.e. date and time (i.e. start time and end time))    		     | ...displaying the data?                             | ScheduleVisitUI          | Pure Fabrication                                                                                   |
| Step 5: type requested data  		                                                    | ...saving the inputted data?                        | VisitRequest             | IE: object created in step 1 has its own data.                                                     |
| Step 6: show data and ask for confirmation  		                                     | ...displaying a summary of submitted data?          | ScheduleVisitUI          | Pure Fabrication                                                                                   |              
| Step 7: submit 		                                                                  | ...validating the data?	                            | ScheduleVisitRepository  | IE: knows all its visit requests                                                                   | 
|                                                                                    | ...saving the created visit request?                | ScheduleVisitRepository  | IE: owns all its visit requests                                                                    |
|                                                                                    | ...knowing the employees email in the system?       | EmployeeRepository       | Creator (Rule 3): EmployeeRepository contains all the employees information present in the system. |
| Step 8: display operation success  		                                              | ...informing operation success?                     | ScheduleVisitUI          | IE: is responsible for user interactions.                                                          | 


### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are: 

 * VisitRequest
 * Advertisement
 * AdvertisementsListDTO
 * Messages

Other software classes (i.e. Pure Fabrication) identified: 

 * ScheduleVisitUI  
 * ScheduleVisitController
 * ScheduleVisitRepository
 * ClientRepository
 * AdvertisementRepository
 * AdvertisementMapper
 * Authentication Repository


## 3.2. Sequence Diagram (SD)

### Alternative 1 - Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/us009-sequence-diagram-full.svg)


### Alternative 2 - Split Diagram

This diagram shows the same sequence of interactions between the classes involved in the realization of this user story, but it is split in partial diagrams to better illustrate the interactions between the classes.

It uses interaction occurrence.

![Sequence Diagram - split](svg/us009-sequence-diagram-split.svg)

**Get Current User Email**

![Sequence Diagram - Partial - Get Current User Email](svg/us009-sequence-diagram-partial-get-current-user-email.svg)

**Get Current Client Name**

![Sequence Diagram - Partial - Get Current Client Name](svg/us009-sequence-diagram-partial-get-current-client-name.svg)

**Get Current Client Phone Number**

![Sequence Diagram - Partial - Get Current Client Phone Number](svg/us009-sequence-diagram-partial-get-current-client-phone_number.svg)

**Get advertisements sorted from the most recent to the oldest**

![Sequence Diagram - Partial - Get advertisements sorted from the most recent to the oldest](svg/us009-sequence-diagram-partial-get-advertisements-sorted.svg)

**Get Advertisements List Dto**

![Sequence Diagram - Partial - Get Advertisements List Dto](svg/us009-sequence-diagram-partial-get-advertisements-list.svg)

**Create Visit Request**

![Sequence Diagram - Partial - Create Visit Request](svg/us009-sequence-diagram-partial-create-visit-request.svg)

**Send Email To Agent**

![Sequence Diagram - Partial - Send Email To Agent](svg/us009-sequence-diagram-partial-send-message-email-to-agent.svg)


## 3.3. Class Diagram (CD)

![Class Diagram](svg/us009-class-diagram.svg)