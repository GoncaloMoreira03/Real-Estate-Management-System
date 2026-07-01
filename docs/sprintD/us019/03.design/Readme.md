# US 011 - To accept or decline a purchase order

## 3. Design - User Story Realization 

### 3.1. Rationale

**SSD - Alternative 1 is adopted.**

| Interaction ID                                                                           | Question: Which class is responsible for...                         | Answer                      | Justification (with patterns)                                                              |
|:-----------------------------------------------------------------------------------------|:--------------------------------------------------------------------|:----------------------------|:-------------------------------------------------------------------------------------------|
| Step 1: ask to divide stores into two subsets		                                          | ...interacting with the agent?                                      | DivideIntoSubsetsUI         | Pure Fabrication                                                                           |
| 			  		                                                                                  | ...coordinating the US?                                             | DivideIntoSubsetsController | Controller                                                                                 |
| 			  		                                                                                  | ... knowing the purchase orders in the system?                      | OrdersRepository            | Creator (Rule 1): OrdersRepository contains all the purchase orders present in the system. |
|                                                                                          | ... knowing the stores in the system?                               | StoreRepository             | Creator (Rule 1): StoreRepository contains all the stores present in the system            |
|                                                                                          | ... transforming a set of purchase orders in a list of dto?         | DealsMapper                 | Low coupling: Mapper is independent and isolated                                           |
| Step 2: request data (i.e. number of stores) 		                                          | ...displaying the data? 							                                     | DivideIntoSubsetsUI         | Pure Fabrication                                                                           |
| Step 3: type requested data 		                                                           | ...saving the selected data?                                        | StoreRepository             | Information Expert: Knows all its stores                                                   |
| Step 4: display the two subsets, the difference between them and the execution time   		 | ...displaying the data?                                             | DivideIntoSubsetsUI         | Pure Fabrication                                                                           |
| 	                                                                                        | ...saving the selected data?                                        | StoreRepository             | Information Expert: Knows all its stores                                                   |
|                                                                                          | ...informing operation success?                                     | DivideIntoSubsetsUI         | Information Expert: Is responsible for user interactions.                                  |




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

![Sequence Diagram - Full](svg/us019-sequence-diagram-full.svg)

### Alternative 2 - Split Diagram

![Sequence Diagram - Split](svg/us019-sequence-diagram-split.svg)

**Get Deals**

![Sequence Diagram - Partial - Get Deals](svg/us019-sequence-diagram-partial-get-deals.svg)

**Generate Subsets**

![Sequence Diagram - Partial - Generate Subsets](svg/us019-sequence-diagram-partial-generate-subsets.svg)

## 3.3. Class Diagram (CD)

![Class Diagram](svg/us019-class-diagram.svg)