# US 017 - To list all deals made

## 1. Requirements Engineering


### 1.1. User Story Description


As a network manager, I want to list all deals made.


### 1.2. Customer Specifications and Clarifications 


**From the specifications document:**

> Client submits a purchase order to buy a property (house, land or apartment) which the agent chooses to accept or decline.
> An email should be generated and sent after the agent accepts or declines the offer.
> All the other offers for the respective property should be declined after the acceptance of one offer.


**From the client clarifications:**

> **Question:** What should be the default order of the deals when displaying them to the network manager?
> 
> **Answer:** The default is to sort deals from the most recent ones to the oldest ones.

> **Question:** In this User Story it is requested that "All deals made" are listed. Are these deals just accepted purchase requests, or are declined purchase requests also included? 
>
> **Answer:** A deal takes place when the proposed purchase/renting is accepted.

> **Question:** According to the project description "The manager of the network intends to analyze the performance of each of the branches and the global behavior of the network daily." With this sentence, it is implied that the Network manager has access to all data regarding the deals made in each agency. 
Now, in the requirements document that was provided the US017's description is "As a network manager, I want to list all deals made.". Can you confirm that we are analyzing the deals made in all the branches all together?
>
> **Answer:** Yes, we are analyzing the deals made in all the branches all together.

> **Question:** Regarding the Algorithms, is it supposed to be one for each sorting order, or must both algorithms present both sorting orders?
> 
> **Answer:** The two algorithms can be used for both sorting orders.

> **Question:** We have to present information about the deal, but is it necessary to display any information about the agent/agency that oversees the deal?
>
> **Answer:** Yes, show the store ID and the store name.

### 1.3. Acceptance Criteria

* **AC1:** The actor should be able to sort all properties by property area (square feet) in descending/ascending order.
* **AC2:** Two sorting algorithms should be implemented (to be chosen manually by the network manager).
* **AC3:** Worst-case time complexity of each algorithm should be documented in the application user manual that must be delivered with the application (in the
annexes, where algorithms should be written in pseudocode).


### 1.4. Found out Dependencies

* There is a dependency to "US002 - To publish a sale" because the agent is able to publish an announcement on his own.
* There is a dependency to "US003 To register a new employee" because for the agent to be able to publish the sale announcement,
  he needs to be registered in the system as an employee.
* There is a dependency to "US004 - To submit a request" because the agent is only able to publish the announcement request if there is
  a request for listing a property sale or rent submitted by the client.
* There is a dependency to "US007 To register a client in the system" because the owner who is contacting the agent
  must be registered in the system.
* There is a dependency to "US008 - To post an announcement request" because the agent needs to analyse the client's request for it to be posted.
* There is a dependency to "US010 - To place an order for a property" because, in order to list purchase orders for properties, we need at least one order submitted in the system.
* There is a dependency to "US011 - To accept or decline real estate purchase orders" because only when a purchase order is accepted it becomes a deal.
* There is a dependency to "US012 - To import information from a legacy system" because external files can contain deals.

### 1.5 Input and Output Data


**Input Data:**

* Typed data:
  * none
  
* Selected data: 
  * Ascending or descending property area sorting
  * Sorting algorithm

**Output Data:**
* (In)Success of the operation
* List of all deals made

### 1.6. System Sequence Diagram (SSD)

**Other alternatives might exist.**

#### Alternative One

![System Sequence Diagram - Alternative One](svg/us017-system-sequence-diagram.svg)

### 1.7 Other Relevant Remarks

* None