# US 011 - To accept or decline a purchase order

## 3. Design - User Story Realization 

### 3.1. Rationale

**SSD - Alternative 1 is adopted.**

| Interaction ID                                                                  | Question: Which class is responsible for...                         | Answer                          | Justification (with patterns)                                                 |
|:--------------------------------------------------------------------------------|:--------------------------------------------------------------------|:--------------------------------|:------------------------------------------------------------------------------|
| Step 1: Ask to answer the appointment request                                   | ...interacting with the client?                                     | AnswerAppointmentUI             | Pure Fabrication                                                              |
| 			  		                                                                         | ...coordinating the US?                                             | AnswerAppointmentController | Controller                                                                    |
| 			  		                                                                         | ...knowing the current client?                                      | UserSession                     | Information Expert: Holds the current client session                          |
| 			  		                                                                         | ...knowing the client repository?                                   | Repositories        | Creator (Rule 1): Repositories contains the client repository.                |
 |                                                                                 | ...transforming a list of clients into a list of DTOs?              | ClientMapper	         | Low coupling:Mapper is independent and isolated                               |
|                                                                                 | ...transforming a list of visits into a list of DTOs?               | VisitRequestMapper             | Low coupling: Mapper is independent and isolated                              |
| Step 2: Get the client list 		                                                  | ...retrieving the client list?						                                | AnswerAppointmentController	          | Controller                                                                    |
|                                                                                 | ...accessing the client repository?                                 |      Repositories                                 | Creator (Rule 1): Repositories contains the client repository                 |
|                                                                                 | ...transforming a client list into a list of client DTOs?           |         ClientMapper                              | Low coupling: Mapper is independent and isolated                              |
| Step 3: Get the visit requests list 		                                          | ...retrieving the visit requests list?                              | AnswerAppointmentController         | Controller                                                                    |
|                                                                                 | ...accessing the schedule visit repository?                         |     Repositories	                                | Creator (Rule 1): Repositories contains the schedule visit repository         |
|                                                                                 | ...transforming a list of visits into a list of visit request DTOs? |        VisitRequestMapper                             | Low coupling: Mapper is independent and isolated                              |
| Step 4: Get the advertisement by client email   		                              | ...retrieving the advertisement by client email?                    | AnswerAppointmentController	             | Controller                                                                    |
| Step 5: Get the visit request	                                                  | ...retrieving the visit request?	                                   | AnswerAppointmentController        | Controller                                                                    |
| Step 6: Display agent info  		                                                  | ...displaying the agent information?                                | AnswerAppointmentUI        | Pure Fabrication                                                              |              
| Step 7: Display visit request info                                              | ...displaying the visit request information?                        | AnswerAppointmentUI      | Pure Fabrication                                                              | 
| Step 8: Send notification                                                       | ...sending the notification?                                        | AnswerAppointmentController       | Controller                                                                    |
| Step 9: Confirm or decline the appointment request                              | ...interacting with the client?                                     | AnswerAppointmentUI         | Pure Fabrication                                                              |
| Step 10: Client confirms the appointment request                                | ...confirming the appointment request?                              |  AnswerAppointmentUI                           | 	Pure Fabrication                                                             |
| Step 11: Display appointment scheduled message                                  | ...displaying the appointment scheduled message?                    |   AnswerAppointmentUI                                             |   Pure Fabrication                                                                             |
| Step 12: Client declines the appointment request                                | ...declining the appointment request?                               | AnswerAppointmentUI                                              |   Pure Fabrication                                                                             |
| Step 13: Explain the reason for not accepting the appointment request           | ...interacting with the client?                                     |  AnswerAppointmentUI                                              |     Pure Fabrication                                                                           |




### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are: 

 * VisitRequest
 * Client
 * Advertisement

Other software classes (i.e. Pure Fabrication) identified: 

 * ManagePurchaseOrderUI  
 * ManagerPurchaseOrderController
 * SceduleVisitRepository
 * VisitRequestMapper
 * ClientMaper
 * ClientRepository



## 3.2. Sequence Diagram (SD)

### Alternative 1 - Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/us20-sequence-diagram-full.svg)



## 3.3. Class Diagram (CD)

![Class Diagram](svg/us20-class-diagram.svg)