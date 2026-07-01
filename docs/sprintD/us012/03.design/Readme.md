# US 012 - To import information from a legacy system

## 3. Design - User Story Realization

### 3.1. Rationale

**SSD - Alternative 1 is adopted.**

| Interaction ID                                            | Question: Which class is responsible for...       | Answer                  | Justification (with patterns)                                                                   |
|:----------------------------------------------------------|:--------------------------------------------------|:------------------------|:------------------------------------------------------------------------------------------------|
| Step 1: ask to import information from a legacy system 		 | ...interacting with the system administrator?     | LegacySystemUI          | Pure Fabrication                                                                                |
| 			  		                                                   | ...coordinating the US?                           | LegacySystemController  | Controller                                                                                      |
| 			  		                                                   | ..knowing the advertisements lists in the system? | AdvertisementRepository | Creator (Rule 1): AdvertisementRepository contains all the advertisements present in the system |
| 			  		                                                   | ...knowing the properties in the system?          | PropertyRepository      | Creator (Rule 1): PropertyRepository contains all the properties present in the system          |
|                                                           | ...knowing the clients in the system?             | ClientRepository        | Creator (Rule 1): ClientRepository contains all the clients present in the system               |
|                                                           | ...knowing the addresses in the system?           | AddressRepository       | Creator (Rule 1): AddressRepository contains all the addresses present in the system            |
|                                                           | ...knowing the stores in the system?              | StoreRepository         | Creator (Rule 1): StoreRepository contains all the stores present in the system                 |
|                                                           | ...knowing the employees in the system?           | EmployeeRepository      | Creator (Rule 1): EmployeeRepository contains all the employees present in the system           |
|                                                           | ...knowing the orders in the system?              | OrderRepository         | Creator (Rule 1): OrderRepository contains all the orders present in the system                 |
| Step 2: request data (i.e. CSV file name) 		              | ...displaying the data? 							                   | LegacySystemUI          | Pure Fabrication                                                                                |
| Step 3: type requested data  		                           | ...saving the inputted data?                      |                         | IE: knows all its files                                                                         |
|                                                           | ...creating a                                     |                         |                                                                                                 |
| Step 4: show data and display operation success    		     | ...informing operation success?                   | LegacySystemUI          | IE: is responsible for user interactions.                                                       |


### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are:

* Advertisement

Other software classes (i.e. Pure Fabrication) identified:

* LegacySystemUI
* LegacySystemController


## 3.2. Sequence Diagram (SD)

### Alternative 1 - Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/us012-sequence-diagram-full.svg)

### Alternative 2 - Split Diagram

This diagram shows the same sequence of interactions between the classes involved in the realization of this user story, but it is split in partial diagrams to better illustrate the interactions between the classes.

It uses interaction occurrence.

![Sequence Diagram - split](svg/us012-sequence-diagram-split.svg)

**Create Property Empty**

![Sequence Diagram - Partial - Create Property Empty](svg/us012-sequence-diagram-partial-create-property-empty.svg)

**Create House**

![Sequence Diagram - Partial - Create House](svg/us002-sequence-diagram-partial-create-house.svg)

**Create Residence**

![Sequence Diagram - Partial - Create Residence](svg/us002-sequence-diagram-partial-create-residence.svg)

**Create Land**

![Sequence Diagram - Partial - Create Land](svg/us002-sequence-diagram-partial-create-property.svg)

**Create Address**

![Sequence Diagram - Partial - Create Address](svg/us012-sequence-diagram-partial-create-address.svg)

**Create Client**

![Sequence Diagram - Partial - Create Client](svg/us012-sequence-diagram-partial-create-client.svg)

**Create Store**

![Sequence Diagram - Partial - Create Store](svg/us012-sequence-diagram-partial-create-store.svg)

**Create Employee**

![Sequence Diagram - Partial - Create Employee](svg/us012-sequence-diagram-partial-create-employee.svg)

**Create Advertisement**

![Sequence Diagram - Partial - Create Advertisement](svg/us012-sequence-diagram-partial-create-advertisement.svg)

**Create Purchase Order**

![Sequence Diagram - Partial - Create Purchase Order](svg/us012-sequence-diagram-partial-create-purchase-order.svg)

**Get deal**

![Sequence Diagram - Partial - Get Deal](svg/us012-sequence-diagram-partial-get-deal.svg)

## 3.3. Class Diagram (CD)

![Class Diagram](svg/us012-class-diagram.svg)