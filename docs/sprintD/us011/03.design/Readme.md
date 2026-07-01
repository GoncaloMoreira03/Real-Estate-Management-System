# US 011 - To accept or decline a purchase order

## 3. Design - User Story Realization 

### 3.1. Rationale

**SSD - Alternative 1 is adopted.**

| Interaction ID                                                                                                   | Question: Which class is responsible for...                         | Answer                          | Justification (with patterns)                                                                      |
|:-----------------------------------------------------------------------------------------------------------------|:--------------------------------------------------------------------|:--------------------------------|:---------------------------------------------------------------------------------------------------|
| Step 1: Ask to list all purchase orders		                                                                        | ...interacting with the agent?                                      | ManagerPurchaseOrderUI          | Pure Fabrication                                                                                   |
| 			  		                                                                                                          | ...coordinating the US?                                             | ManagerPurchaseOrdersController | Controller                                                                                         |
| 			  		                                                                                                          | ...knowing the agent using the system?                              | UserSession                     | Information Expert: cf. A&A component documentation                                                |
| 			  		                                                                                                          | ... knowing the purchase orders in the system?                      | PurchaseOrdersRepository        | Creator (Rule 1): PurchaseOrdersRepository contains all the purchase orders present in the system. |
 |                                                                                                                  | ... ordering the list of orders by the order amount and by the date | AmountAndDateComparator         | High cohesion and low coupling                                                                     |
|                                                                                                                  | ... transforming a set of purchase orders in a list of dto?         | PurchaseOrderMapper             | Low coupling: Mapper is independent and isolated                                                   |
| Step 2: Show the property types (i.e land, house, apartment) and ask to select one 		                            | ...displaying the data? 							                                     | ManagerPurchaseOrderUI          | Pure Fabrication                                                                                   |
| Step 3: Select one property type 		                                                                              | ...saving the selected data?                                        | PurchaseOrderRepository         | Information Expert: Knows all its purchase orders                                                  |
| Step 4: List all the purchase orders grouped by advertisement and sorted by the highest amount (descending)   		 | ...displaying the data?                                             | ManagerPurchaseUI               | Pure Fabrication                                                                                   |
| Step 5: Select one of the purchase orders 		                                                                     | ...saving the selected data?                                        | PurchaseOrderRepository         | Information Expert: Knows all its purchase orders                                                  |
| Step 6: Ask the agent to accept or decline the order  		                                                         | ...displaying the data?                                             | ManagerPurchaseOrderUI          | Pure Fabrication                                                                                   |              
| Step 7: Select accept                                                                                            | ...saving the selected data?	                                       | PurchaseOrderRepository         | Information Expert: Knows all its purchase orders                                                  | 
| Step 9: Select decline                                                                                           | ...saving the selected data?                                        | PurchaseOrderRepository         | Information Expert: Knows all its purchase orders                                                  |
| Step 10: Inform operation success                                                                                | ...informing operation success?                                     | ManagerPurchaseOrderUI          | Information Expert: Is responsible for user interactions.                                          |




### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are: 

 * PurchaseOrder
 * Advertisement

Other software classes (i.e. Pure Fabrication) identified: 

 * ManagePurchaseOrderUI  
 * ManagerPurchaseOrderController
 * PurchaseOrderRepository
 * PurchaseOrderMapper
 * AmountAndDateComparator
 * SendEmailDecliningPurchaseOrder
 * SendEmailAcceptingPurchaseOrder


## 3.2. Sequence Diagram (SD)

### Alternative 1 - Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/us11-sequence-diagram-full.svg)

### Alternative 2 - Partial Diagram
![Sequence Diagram - Full](svg/us11-sequence-diagram-partial-get-logged-agent.svg)

## 3.3. Class Diagram (CD)

![Class Diagram](svg/us11-class-diagram.svg)