# US 007 - To register a client in the system

## 3. Design - User Story Realization 

### 3.1. Rationale

**SSD - Alternative 1 is adopted.**

| Interaction ID                        | Question: Which class is responsible for...           | Answer              | Justification (with patterns)                                        |
|:--------------------------------------|:------------------------------------------------------|:--------------------|:---------------------------------------------------------------------|
| Step 1: ask to make an order   		     | ...interacting with the client?                       | OrderUI             | Pure Fabrication                                                     |
| 			  		                               | ...coordinating the US?                               | OrderController     | Controller                                                           |
| 			  		                               | ...accessing repositories?                            | OrderController     | Information expert                                                   |
| 			  		                               | ... getting users?                                    | OrderController     | Information expert                                                   |
| 			  		                               | ... getting current session?                          | OrderController     | Information expert                                                   |
| 			  		                               | ... getting advertisements?                           | OrderController     | Information expert                                                   |
| Step 2 		                             | ...displaying the advertisements? 	                   | OrderUI             | UI is responsible for user interactions                              |
 | Step 3: type requested data  		       | ...requesting the order amount?                       | OrderUI             | UI is responsible for user interactions                              |
| Step 4:   		                          | ...asking for order confirmation?                     | OrderUI             | UI is responsible for user interactions                              |
|   		                           | ...checking for any orders that haven't been declined | OrderController     | information expert                                                   |
|    		                          | ...creating the orderDTO                              | OrderController     | information expert                                                   |              
|   		                           | ...converting DTO to Entity domain                    | PurchaseOrderMapper | Mapper is responsible for converting DTO to Entity and Entity to DTO | 
|   		                           | ...adding order to repository                         | OrderController     | Information Expert                                                   | 
| Step 5: display operation success  		 | 	...informing operation success?                      | OrderUI             | UI is responsible for user interactions                             | 


### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are: 

 * PurhcaseOrder

Other software classes (i.e. Pure Fabrication) identified: 

 * OrderUI  
 * OrderController
 * OrderRepository




## 3.2. Sequence Diagram (SD)

### Alternative 1 - Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/us010-sequence-diagram-full.svg)

## 3.3. Class Diagram (CD)

![Class Diagram](svg/us010-class-diagram.svg)