# US 007 - To register a client in the system

## 3. Design - User Story Realization 

### 3.1. Rationale

**SSD - Alternative 1 is adopted.**

| Interaction ID | Question: Which class is responsible for...                             | Answer                         | Justification (with patterns)                                     |
|:---------------|:------------------------------------------------------------------------|:-------------------------------|:------------------------------------------------------------------|
| Step 1  		     | ...interacting with the actor?                                          | ListEmployeeUI                 | Pure Fabrication                                                  |
| 			  		        | ...coordinating the US?                                                 | ListEmployeeController         | Controller                                                        |
| 			  		        | ...knowing the user that is operating the system?                       | UserSession                    | Information Expert                                                |
|                |                                                                         | Employee                       | Information Expert: it has the data needed for each employee      |
|                |                                                                         | Store                          | Information Expert: Know its own employees                        |
| 			  		        | ... knowing each store?                                                 | StoreRepository                | Information Expert                                                |
|                | ... knowing the number of properties in each store                      | AdvertisementRequestRepository | Information Expert                                                |
|                | ... having the capabilitiy to sort the stores by properties?            | SortStore                      | Pure Fabrication                                                  |
|                | ... having the capabilitiy to sort the employees by alphabetical order? | SortEmployee                   | Pure Fabrication                                                  |
| Step 2		       | ...displaying the data? 							                                         | ListEmployeeUI                 | Information Expert: because it has the data to list the meployees |



### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are: 

 * Store
 * Employee

Other software classes (i.e. Pure Fabrication) identified: 

 * ListEmployeeUI  
 * ListControllerController
 * StoreRepository
 * EmployeeRepository
 * AdvertisementRequestRepository
 * SortStore
 * SortEmployee


## 3.2. Sequence Diagram (SD)

### Alternative 1 - Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/us013-sequence-diagram-full.svg)

## 3.3. Class Diagram (CD)

![Class Diagram](svg/us013-class-diagram.svg)