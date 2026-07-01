# US 016 - To respond to the user that scheduled the visit

## 3. Design - User Story Realization

### 3.1. Rationale

**SSD - Alternative 1 is adopted.**

| Interaction ID                                               | Question: Which class is responsible for...              | Answer                                | Justification (with patterns)                                                             |
|--------------------------------------------------------------|----------------------------------------------------------|---------------------------------------|-------------------------------------------------------------------------------------------|
| Step 1: Ask if the agent want to respond to booking requests | ...interacting with the agent?                           | BookingListUI                         | Pure Fabrication                                                                          |
|                                                              | ...coordinating the US?                                  | ManageBookingRequestController        | Controller                                                                                |
|                                                              | ...knowing the agent using the system?                   | BookingListUI                         | Information Expert: Manages user interactions                                             |
|                                                              | ...knowing the booking requests in the system?           | REPO                                  | Information Expert: Contains all booking requests                                         |
| Step 2: List all the booking requests                        | ...displaying the booking requests to the agent?         | BookingListUI                         | Pure Fabrication                                                                          |
| Step 3: Select one booking request                           | ...selecting a booking request?                          | BookingListUI                         | Pure Fabrication                                                                          |
| Step 4: Ask to type an email response                        | ...asking the agent to type a response?                  | BookingListUI                         | Pure Fabrication                                                                          |
| Step 5: Submit response                                      | ...submitting the response?                              | BookingListUI                         | Pure Fabrication                                                                          |
| Step 6: Show the typed response and ask for submission       | ...getting the necessary data for the email?             | CTRL                                  | Low coupling: Controller retrieves data from various sources to compose the email content |
|                                                              |                                                          |                                       |                                                                                           |
| Step 7: Submit confirmation                                  | ...updating the status of the booking request?           | visitRequest                          | Information Expert: Changes the status of the booking request                             |
|                                                              | ...getting the email Service on the file?                | applicationSession                    | Information Expert: Knows all the information to do it.                                   |
|                                                              | ...adapting the email services with the interface?       | GmailServiceAdapter/DEIServiceAdapter | Adapter: adapts different implementations for a common interface.                         |
|                                                              | ...writing the email?                                    | GmailService/DEIService               | Information Expert: Knows all the information to send the email.                          |
|                                                              | ...finding the specific visit request using is DTO copy? | ScheduleVisitRepository               | Information Expert: Knows all the visit requests in the system                            |
|                                                              | ...getting the email Service on the file?                | applicationSession                    | Information Expert: Knows all the information to do it.                                   |
|                                                              | ...allowing the sending of the email?                    | Email (interface)                     | Protected Variations : Protects the system from variations                                |
| Step 8: Display operation success                            | ...displaying the operation success?                     | BookingListUI                         | Pure Fabrication                                                                          |



### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are:

* VisitRequest
* Advertisement
* Property
* Address

Other software classes (i.e. Pure Fabrication) identified:

* BookingListUI
* ManageBookingRequestController
* ScheduleVisitRepository
* DEIsEmailAdapter
* GmailAdapter
* DEIsEmailService
* GmailService


## 3.2. Sequence Diagram (SD)

### Alternative 1 - Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/us016-sequence-diagram-full.svg)

###  Reference Diagram
![Sequence Diagram - Full](svg/us015-sequence-diagram-full-Full_Sequence_Diagram__US015_.svg)

## 3.3. Class Diagram (CD)

![Class Diagram](svg/us016-class-diagram.svg)