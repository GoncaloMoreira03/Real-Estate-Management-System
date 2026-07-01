# US 009 - To leave a message to the agent to schedule a visit to a property

## 1. Requirements Engineering


### 1.1. User Story Description


As a client, I want to leave a message to the agent to schedule a visit to a property of my interest.


### 1.2. Customer Specifications and Clarifications 


**From the specifications document:**

>  After consulting a list of properties, the client can request to schedule a visit to the real estate agent for a specific property to verify its conditions.
The agent receives the request, checks the availability and sends the response. If the customer accepts the order, it is automatically scheduled in the system.


**From the client clarifications:**

> **Question:** Is all the required data for the message typed, or is any of it selected?
>
> **Answer:** For now the information should be typed.


> **Question:** When sending the message, is the visit immediately scheduled after being validated by the system, or is it necessary for the agent to approve it?
>
> **Answer:** No, the client is only making a visit request.


> **Question:** When writing the information to schedule a meeting with the agent, the preferred date and the time slot of the visit should be checked. The client can choose any day of the year? And any time of the day?
> 
>  **Answer:** Any date and time can be specified.


> **Question:** Can the client make multiple schedules in a single message for different properties, or can they only have 1 property per message with multiple schedules?
>
> **Answer:** The client can only schedule a visit to one property at a time. Each time the client schedules a visit, the client should specify, for each day, one or multiple time slots. The time slots should not overlap.
If the client wants to visit more properties, the client should use/run again the visit scheduling feature available in the system.


### 1.3. Acceptance Criteria

* **AC1:** A list of available properties must be shown, sorted from the most recent entries to the oldest.
* **AC2:** The message must also include the client's name, phone number, preferred date and time slot (from x hour to y hour) for the property visit.
* **AC3:** A client may post multiple visit requests, but only if those do not overlap each other.
* **AC4:** The client must receive a success message when the request is valid and registered in the system.


### 1.4. Found out Dependencies

* There is a dependency to "US001 - To display listed properties" since a list of available properties must be shown, sorted from the most recent entries to the oldest.


### 1.5 Input and Output Data

**Input Data:**

* Typed data:
    * date
	* start time	
	* end time
  
* Selected data:
	* Property

**Output Data:**

* The message to the agent
* (In)Success of the operation

### 1.6. System Sequence Diagram (SSD)

**Other alternatives might exist.**

#### Alternative One

![System Sequence Diagram - Alternative One](svg/us009-system-sequence-diagram-alternative-one-System_Sequence_Diagram.svg)

### 1.7 Other Relevant Remarks

* The agent receives the request, checks the availability and sends the response. If the customer accepts the order, it is automatically scheduled in the system.