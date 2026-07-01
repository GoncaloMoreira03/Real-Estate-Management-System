# US 002 - To publish a sale

## 1. Requirements Engineering


### 1.1. User Story Description

As an agent, I can publish any sale announcement on the system, for example received through a phone call.


### 1.2. Customer Specifications and Clarifications


**From the specifications document:**

>   The owner must provide information on: the type of property (apartment, house or land),
the area in m2, the location, the distance from the city centre, the requested price and one or more
photographs. If the property is an apartment or a house, the owner also provides: the number of
bedrooms, the number of bathrooms, the number of parking spaces and the available equipment,
such as central heating and/or air conditioning. In case the property is a house, the existence of a
basement, an inhabitable loft, and sun exposure must be registered as well.

>   Upon receiving the order, the agent sets the commission and publishes the offer in the system.

>   The commission can be a fixed amount or a percentage.

>	All registered information, except the agency commission, can be accessed by the client who intends to
buy or rent the property.

>   The agent should identify, in the system, the owner that wants to sell a property. The agent should
use the owner e-mail address to identify the owner. The owner who is contacting the agent (for example, through a 
phone call) must be registered in the system. The agent that receives the phone call is the property responsible agent. 


**From the client clarifications:**
Friday, 17 of March 2023
> **Question:** Is the phone call the only way the agent can receive the sale announcement? Or he can receive them via e-mail/ letter/ etc.
>
> **Answer:** For now this is the only way.

Tuesday, 21 of March 2023
> **Question:** What would be the attributes of the Owner and Agent?
>
> **Answer:** The Owner attributes are: the name, the citizen's card number, the tax number, the address, the email address and the contact
telephone number. The Agent is an employee of the company.

Wednesday, 22 of March 2023
> **Question:** When the request arrives at the agent, are all the essential characteristics of the property in question already present?
>
> **Answer:** Yes.

Thursday, 23 of March 2023
> **Question:** Does the agent actually have two ways of publishing the sales announcement, one where he inputs everything directly with the owner's assistance 
(owner goes to a company branch), and another where he just takes information already in the system, adds the commission data, and then publishes 
it as a sales announcement instead of a property listing.
> 
> **Answer:** In US2 we get "As an agent, I can publish any sale announcement on the system, for example received through a phone call". 
This will be a feature/functionality of the system. The agent may receive the information by any means.

> **Question:** Does the owner who contacts the company provide the information during the call or is it just for setting up a meeting, "scheduling"?
>
> **Answer:** The owner provides the information.

Friday, 24 of March 2023
> **Question:** Is it necessary to publish the owner atributes on the sale announcement?
>
> **Answer:** No.

> **Question:**  About the agent comission. What is the value for the fixed amount comission? Is it the same for all agents?
>
> **Answer:** (...) The commission is for the agency and for that given property.

> **Question:** If the comission is percentage what is the value? Is it the same for all agents?
>
> **Answer:** There is no maximum and the minimum is 0. The commission is for the agency and for that given property.

> **Question:** If it's a property for lease is the comission value adjusted for the monthly value and contract duration? 
What is the value or method for calculating the comission?
>
> **Answer:** The commission is one value/percentage paid when the transaction is made.

Monday, 27 of March 2023
> **Question:** Is it mandatory for the agent to input the commission value before publishing an announcement?
> 
> **Answer:** Yes.

> **Question:** Are there only 2 types of commission or can the Administrator define more types of commission?
>
> **Answer:** For now we only have two types of commissions.

Tuesday, 28 of March 2023
> **Question:** In one of the previous questions you have stated that for now the only way that an agent can receive the request 
to publish an announcement is through a phone call, however in the primary data necessary to create an announcement it's said that 
it's necessary to upload at least one photo of the property. Taking that into consideration, the announcement can't be fully made by 
only communicating with the owner through a phone call, how is it possible for an agent to publish an announcement without all the necessary data?
>
> **Answer:** The owner can send the photograph by e-mail or any other means. The owner can even deliver the photograph to the store.

> **Question:** Another doubt that has emmerged is related to the identification of the owner of the property, isn't it required 
that the owner identifies themselves in the announcement ?
>
> **Answer:** Info about the owner is not published.

Tuesday, 28 of March 2023
> **Question:** Are all the criteria for publishing the sale of a property in the system mandatory, or is there any data that the
owner can choose not to give?
>
> **Answer:** The number of bathrooms, the available equipment and the sun exposure are not mandatory. At least one photograph is required.

Wednesday, 29 of March 2023
> **Question:** When the agent receives the phone call is it the agent who registers the order in the system or has the order already 
been entered into the system by the owner? Or is the phone call just for the owner to tell the agent that he registered a request in the system?
>
> **Answer:** The agent registers the order in the system.

Saturday, 15 of April 2023
> **Clarification:** In US2 the agent should identify, in the system, the owner that wants to sell a property. 
The agent should use the owner e-mail address to identify the owner. The owner who is contacting the agent (for example, through a phone call) must be registered in the system. 
The agent that receives the phone call is the property responsible agent.

Friday, 21 of April 2023
> **Question:** Is the owner able to edit an already active listing of a property? If so, do the edits need to be accepted by the agent before being published?
> 
> **Answer:** No.

> **Question:** Does the agent only register the request in the system that he receives from the owner in a phone call, or can he (the agent) 
also accept/reject requests that the owner registers in the system (without a phone call)?
>
> **Answer:** The agent only publishes the sale announcement that he receives from the owner in a phone call.
(...) I also said that the agent that receives the phone call is the property responsible agent.

Tuesday, 2 of May 2023
> **Question:** The client previously stated that if the announcement is made through a phone call between the Owner and the agent, 
the Owner´s information wasn't needed, and therefore it wasn't recorded in the system. My question is whether this decision still applies even with the introduction of US007 (client/user registration)?
>
> **Answer:** I already clarified this point: "The agent should identify, in the system, the owner that wants to sell a property. 
The agent should use the owner e-mail address to identify the owner. The owner who is contacting the agent (for example, through a phone call) must be registered in the system. 
The agent that receives the phone call is the property responsible agent."

Monday, 29 de May de 2023
> **Question:** Are the SMSs created the same way as the emails? The emails are made through a text file, are the SMS notifications the same way?
>
> **Answer:** A file named SMS.txt should be used.

> **Question:** Which number should be used to send the SMS, the responsible agent's number or the agency where the agent works?
>
> **Answer:** The responsible agent phone number.

> **Question:** In the Acceptance Criteria number 2 of the new refinement to the US002, it is stated that "The notification must include the property identification...". 
Is this property identification the address of said property or something else?
> 
> **Answer:** Yes, the identification is the property address.

Wednesday, 31 of May 2023
> **Question:** Will we need to implement Java FX for this US, despite it already being built for console?
>
> **Answer:** US2 is a US from Sprint A. Therefore you do not need to implement a Graphical User Interface (GUI) for this US.
The GUI requirement is only for USs introduced in Sprint D.


### 1.3. Acceptance Criteria

* **AC1:** The owner must provide all the information of the property they intend to sell to the agent.
* **AC2:** All registered information, except the agency commission, can be accessed by the client who intends to buy or rent the property.
* **AC3:** The agent should identify, in the system, the owner that wants to sell a property (using the owner's e-mail). 
* **AC4:** The owner who is contacting the agent must be registered in the system.
* **AC5:** The commission has no maximum and the minimum is 0. 
* **AC6:** The commission is for the agency and for that given property.
* **AC7:** It is mandatory for the agent to input the commission value before publishing an announcement.
* **AC8:** Information about the owner is not published.
* **AC9:** The number of bathrooms, the available equipment and the sun exposure are not mandatory. 
* **AC10:** At least one photograph is required.
* **AC11:** An SMS notification should be sent to the owner when the listing of the property becomes available.
* **AC12:** A file named SMS.txt should be used.
* **AC13:** The notification must include the property identification and the date it became available.
* **AC14:** The notification must include the name and phone number of the responsible Agent.


### 1.4. Found out Dependencies

* There is a dependency to "US003 To register a new employee" because for the agent to be able to publish the sale announcement,
  he needs to be registered in the system as an employee.
* There is a dependency to "US007 To register a client in the system" because the owner who is contacting the agent 
  must be registered in the system.

### 1.5 Input and Output Data

**Input Data:**

* Typed data:
  * Owner's email address
  * Area (square feet)
  * Distance from the city centre (miles)
  * Requested price (USD)
  * Address (i.e. street name, city name, zip code and district)
  * One or more photographs (URI)
  * Number of bedrooms
  * Number of bathrooms (optional)
  * Number of parking spaces
  * Fixed ammount
  * Percentage
  * Date

* Selected data:
  * Type of property (apartment, house or land)
  * Existence of basement
  * Existence of inhabitable loft
  * Sun exposure (optional)
  * Available equipment (central heating and/or air conditioning) (optional)
  * Type of commission


**Output Data:**

* Sale announcement published
* (In)Success of the operation

### 1.6. System Sequence Diagram (SSD)

#### Alternative One

![System Sequence Diagram - Alternative One](svg/us002-system-sequence-diagram-System_Sequence_Diagram__SSD____US002.svg)


### 1.7 Other Relevant Remarks

* The commission is one value/ percentage paid when the transaction is made.