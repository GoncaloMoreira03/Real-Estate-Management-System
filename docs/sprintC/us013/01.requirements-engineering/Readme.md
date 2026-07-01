# US 007 - To register a client in the system

## 1. Requirements Engineering


### 1.1. User Story Description


As a network manager, I want to list all employees working in every store of the network.


### 1.2. Customer Specifications and Clarifications 


**From the specifications document:**

>Each store in the network has a store manager and the set of stores is managed by a store network manager.
>The main functions of a store manager are to monitor and streamline the branch with the aim of getting to know better the business carried out and to analyse and evaluate the performance of employees.

**From the client clarifications:**

> **Question:** Do you want a list where the header is ID, the name of the store, and the total number of listings that the store has?
> **Answer:** Yes.

> **Question:** And the alphabetical list of employees of that store repeated from the store with the most property listings to the one with the least property listings.
> **Answer:** The answer to this question is to read carefully the acceptance criteria for this US and discuss them with your team...



### 1.3. Acceptance Criteria


* **AC1:** The list of employees should be alphabetically sorted and grouped by store.
* **AC2:** Stores should be sorted according to their property listings, from the one with more listings to the one with less listings.
* **AC3:** Each store should state how many property listings it has.
### 1.4. Found out Dependencies

*  US002 Publish an announcement - is a dependency because a property is needed
*  US003 Register a new employee - is a dependency because the network manager needs to be registed in the system.
*  US005 Register a store - is a dependency because a store is needed

### 1.5 Input and Output Data


**Input Data:**

* Typed data:


**Output Data:**

* (In)Success of the operation
* The employee list sorted by alphabetical order and grouped by store.The stores are sorted by number of properties.

### 1.6. System Sequence Diagram (SSD)

**Other alternatives might exist.**

#### Alternative One

![System Sequence Diagram - Alternative One](svg/us007-system-sequence-diagram-alternative-one-System_Sequence_Diagram__SSD____US007.svg)

### 1.7 Other Relevant Remarks

* None