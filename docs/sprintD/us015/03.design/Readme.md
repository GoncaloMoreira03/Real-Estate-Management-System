# US 011 - To accept or decline a purchase order

## 3. Design - User Story Realization 

### 3.1. Rationale

**SSD - Alternative 1 is adopted.**

| Interaction ID                                                                                                                       | Question: Which class is responsible for...                         | Answer                  | Justification (with patterns)                             |
|:-------------------------------------------------------------------------------------------------------------------------------------|:--------------------------------------------------------------------|:------------------------|:----------------------------------------------------------|
| Step 1: Ask to list all visit requests		                                                                                             | ...interacting with the agent?                                      | BookingListUI           | Pure Fabrication                                          |
| 			  		                                                                                                                              | ...coordinating the US?                                             | BookingListController   | Controller                                                |
| Step 2: Ask to input the begin date of the filter		                                                                                  | ...displaying the UI for the agent to input the begin date? 							 | BookingListUI           | Pure Fabrication                                          |
| Step 3: Inputs the begin date 		                                                                                                     | ...saving the inputted data?                                        | BookingListUI           | Pure Fabrication                                          |
| Step 4: Ask to input the end date of the filter  		                                                                                  | ...displaying the UI for the agent to input the end date?           | BookingListUI           | Pure Fabrication                                          |
| Step 5:  Inputs the end date		                                                                                                       | ...saving the inputted data?                                        | PurchaseOrderRepository | Information Expert: Knows all its purchase orders         |
| Step 6: Displays the list of visit requests that are between the begin date and end date and sorts them with the algorithm  		       | ...displaying the visit requests                                    | BookingListUI           | Pure Fabrication                                          |              




### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are: 

 * VisitRequest
 * Advertisement

Other software classes (i.e. Pure Fabrication) identified: 

 * BookingListUI
 * BookingListController



## 3.2. Sequence Diagram (SD)

### Alternative 1 - Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/us11-sequence-diagram-full.svg)


## 3.3. Class Diagram (CD)

![Class Diagram](svg/us11-class-diagram.svg)