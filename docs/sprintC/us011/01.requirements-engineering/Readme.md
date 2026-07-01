# US 011 - To  accept or decline real estate purchase orders

## 1. Requirements Engineering


### 1.1. User Story Description


As an agent, I want to list real estate purchase orders to accept or decline a
purchase order for a property. After accepting or declining, an email notification
should be sent to the customer.


### 1.2. Customer Specifications and Clarifications 


**From the specifications document:**

> Client submits a purchase order to buy a property (house, land or apartment) which the agent chooses to accept or decline.
> An email should be generated and sent after the agent accepts or declines the offer.
> All the other offers for the respective property should be declined after the acceptance of one offer.


**From the client clarifications:**

> **Question:** Does grouping purchase orders by property mean that only properties are displayed, and only after a property is selected are its requests shown? Or are all the requests shown but requests of the same property are shown together?
> 
> **Answer:** The system should show (to the agent) a list of properties that have purchase orders. For each property the system should show a list of purchase orders. Typically, we have a small number of purchase orders, and we want all orders shown (by property) without selecting a property in particular.

> **Question:** When properties are sorted form oldest to most recent, does this relate to when the property was added to the system or the property's date of construction? 
>
> **Answer:** This sorting should be made using the date when the property announcement was published by the agent.

> **Question:** The notification should be sent to the client, but we need to consider this client the owner or the potential buyer?
>
> **Answer:** The client is the registered user that placed the order (in US10).

> **Question:** Assuming the previous answer is the potential buyer, should the owner be informed about the sale success?
> 
> **Answer:** The owner will be contacted by means of a phone call. This is not a feature of the system.

> **Question:**  Is it convenient to give the ability to filter the properties by their attributes when the agent is listing them?
>
> **Answer:** No. We always have a low number of purchase orders. Please check AC1.

> **Question:** Regarding US011 should we provide all the property characteristics to assist agents in choosing the appropriate purchase order? If so, is it required to display the amount established by the property owner?
>
> **Answer:** Yes. Yes.

### 1.3. Acceptance Criteria


* **AC1:** The list of purchase orders should be grouped by property. The properties
  should be sorted from the oldest to the most recent one. For each property, the
  list of purchase orders should be sorted by the amount offered, the highest offer
  must appear first.
* **AC2:** For each offer, the agent must be able to accept or decline it. The action of
  accepting or declining an offer should trigger an email notification to the client.
* **AC3:** When a purchase order is accepted, all the other orders should be declined,
  and a message sent to the client.
* **AC4:** If a property does not contain any offers, the system should show an empty
  list of offers.

### 1.4. Found out Dependencies


*   There is a dependency with US010 because, in order to list purchase orders for properties, we need at least one order submitted in the system.
*   There is a dependency with US003, since the only users capable of accepting and declining purchase offers are users with the role AGENT, so at least one Agent must be registered in the system.
*   There is a dependency with US007, since only users with the role CLIENT are able to submit purchase offers, so at least one CLIENT must be registered in the system.
*   There is a dependency with US008 and US002, since a purchase offer is related to an Advertisement.

### 1.5 Input and Output Data


**Input Data:**
* (none)


* Selected data: 
    * Property type
    * Purchase order
* Typed data:
	* Decision (i.e accept or decline)

**Output Data:**
* (In)Success of the operation

### 1.6. System Sequence Diagram (SSD)

**Other alternatives might exist.**

#### Alternative One

![System Sequence Diagram - Alternative One](svg/us011-system-sequence-diagram.svg)

### 1.7 Other Relevant Remarks

* None