# US 002 - To publish a sale 

## 3. Design - User Story Realization 

### 3.1. Rationale

**SSD - Alternative 1 is adopted.**

| Interaction ID                                                                                     | Question: Which class is responsible for...        | Answer                  | Justification (with patterns)                                                                      |
|:---------------------------------------------------------------------------------------------------|:---------------------------------------------------|:------------------------|:---------------------------------------------------------------------------------------------------|
| Step 1: the agent asks to publish a sale announcement		                                            | 	... interacting with the agent?                   | PublishUI               | Pure Fabrication                                                                                   |
| 			  		                                                                                            | 	... coordinating the US?                          | PublishUIController     | Controller                                                                                         |
|                                                                                                    | ... knowing the addresses in the system?           | AddressRepository       | Creator (Rule 1): AddressRepository contains all the addresses present in the system.              |
|                                                                                                    | ...knowing the types of properties in the system?  | PropertyRepository      | Creator (Rule 1): PropertyRepository contains all the properties present in the system.            |
|                                                                                                    | ...knowing the advertisements in the system?       | AdvertisementRepository | Creator (Rule 1): AdvertisementRepository contains all the advertisements present in the system.   |
| Step 2: request data (i.e. owner's email) 		                                                       | ...displaying the data?							                     | PublishUI               | Pure Fabrication                                                                                   |
| Step 3: type request data 		                                                                       | 	...validating submitted data?                     | Advertisement           | IE: object created in step 1 has its own data.                                                     |
|                                                                                                    | ...knowing the clients in the system?              | ClientRepository        | Creator (Rule 1): ClientRepository contains all the clients present in the system.                 |
| Step 6: request data (i.e. total price)                                                            | ...displaying the data?                            | PublishUI               | Pure Fabrication                                                                                   |
| Step 7: type requested data                                                                        | ...validating the data?                            | Advertisement           | IE: object created in step 1 has its own data.                                                     |
| Step 10: show type of property list (i.e. apartment, house or land) and ask to select one 				  		 | ...displaying the types of property options? 	     | PublishUI               | Pure Fabrication                                                                                   | 
| Step 11: select type of property			  		                                                            | 	...selects the type of property?                  | PublishUI               | Pure Fabrication                                                                                   | 
|                                                                                                    | ...setting type of property?                       | PropertyType            | IE: The object created has its own data.                                                           |
| Step 12: request data (i.e. area (m2) and distance from the city centre)  		                       | 	...displaying the data?                           | PublishUI               | Pure Fabrication                                                                                   | 
| Step 13: type requested data                                                                       | ...validating submitted data?                      | Advertisement           | IE: object created in step 1 has its own data.                                                     |
| Step 14: request data (i.e. address (i.e. street name, city name, zip code and district)           | ...displaying the data?                            | AddressRepository       | Information Expert. The object created has its own data.                                           |
| Step 15: type requested data                                                                       | ...validating the data locally?                    | Advertisement           | IE: object created in step 1 has its own data.                                                     |
|                                                                                                    | ...creating the address?                           | Address                 | Information Expert. The object created has its own data.                                           |
| Step 16: request data (i.e. URI)                                                                   | ...displaying the data?                            | PublishUI               | Pure Fabrication                                                                                   |
| Step 17: type requested data                                                                       | ...validating submitted data?                      | Advertisement           | IE: object created in step 1 has its own data.                                                     |
|                                                                                                    | ...creating a property?                            | Property                | Information Expert. The object created has its own data.                                           |
|                                                                                                    | ...validating the data locally?                    | PropertyRepository      | Information Expert. The object created has its own data.                                           |
| Step 18: request data (i.e. number of bedrooms and parking spaces)                                 | ...displaying the data?                            | PublishUI               | Pure Fabrication                                                                                   |
| Step 19: type requested data                                                                       | ...validating submitted data?                      | Advertisement           | IE: object created in step 1 has its own data.                                                     |
| Step 20: request data (i.e. number of bathrooms)                                                   | ...displaying the data?                            | PublishUI               | Pure Fabrication                                                                                   |
| Step 21: type requested data                                                                       | ...validating submitted data?                      | Advertisement           | IE: object created in step 1 has its own data.                                                     |
| Step 22: request data (i.e. available equipment ((i.e. central heating and air conditioning))  	   | ...displaying the data?                            | PublishUI               | Pure Fabrication                                                                                   |
| Step 23: type requested data                                                                       | ...validating submitted data?                      | Advertisement           | IE: object created in step 1 has its own data.                                                     |
|                                                                                                    | ...creating a residence?                           | Residence               | Information Expert. The object created has its own data.                                           |
|                                                                                                    | ...validating the data locally?                    | ResidenceRepository     | Information Expert. The object created has its own data.                                           |
| Step 24: show basement options (i.e. yes or no) and ask to select one 	                            | ...displaying the basement options?                | PublishUI               | Pure Fabrication                                                                                   |
| Step 25: select option                                                                             | ...selects option?                                 | PublishUI               | Pure Fabrication                                                                                   |
| Step 26: show loft options (i.e. yes or no) and ask to select one 	                                | ...displaying loft options?                        | PublishUI               | Pure Fabrication                                                                                   |
| Step 27: select option                                                                             | ...selects option?                                 | PublishUI               | Pure Fabrication                                                                                   |
| Step 28: show sun exposure list (i.e. north, south, east or west) and ask to select one 	          | ...displaying sun exposure list?                   | PublishUI               | Pure Fabrication                                                                                   |
| Step 29: select option                                                                             | ...selects option?                                 | PublishUI               | Pure Fabrication                                                                                   |
|                                                                                                    | ...creating a house?                               | House                   | Information Expert. The object created has its own data.                                           |
|                                                                                                    | ...validating the data locally?                    | HouseRepository         | Information Expert. The object created has its own data.                                           |
| Step 6: show type of commission options (i.e. fixed amount or percentage) and ask to select one 		 | ...displaying types of commissions options?							 | PublishUI               | Pure Fabrication                                                                                   |
| Step 7: select type of commission  		                                                              | 	...selects the type of commissions?               | PublishtUI              | Pure Fabrication                                                                                   |
|                                                                                                    | ...setting type of commission?                     | CommissionType          | IE: The object created has its own data.                                                           |
| Step 8: request data (i.e. fixed amount)                                                           | ...displaying the data?                            | PublishUI               | Pure Fabrication                                                                                   |
| Step 9: type requested data                                                                        | ...validating submitted data?                      | Advertisement           | IE: object created in step 1 has its own data.                                                     |
| Step 10: request data (i.e. percentage)                                                            | ...displaying the data?                            | PublishUI               | Pure Fabrication                                                                                   |
| Step 11: type request data                                                                         | ...validating submitted data?                      | Advertisement           | IE: object created in step 1 has its own data.                                                     |
| Step 12: request data (i.e. date)                                                                  | ...displaying the data?                            | PublishUI               | Pure Fabrication                                                                                   |
| Step 13: type request data                                                                         | ...validating submitted data?                      | Advertisement           | IE: object created in step 1 has its own data.                                                     |
| Step 14: show data and ask for confirmation to publish the announcement 		                         | ...displaying a summary of submitted data?         | PublishUI               | Pure Fabrication                                                                                   |              
| Step 15: submit 		                                                                                 | ...validating the data(local validation)?	         | Advertisement           | IE: owns its data.                                                                                 | 
|                                                                                                    | ...validating the data (global validation)?        | AdvertisementRepository | IE: knows all its advertisements.                                                                  |
|                                                                                                    | ...saving the created advertisement?               | AdvertisementRepository | IE: owns all its advertisements                                                                    |
| Step 20: display operation success  		                                                             | 	...informing operation success?                   | PublishUI               | IE: is responsible for user interactions.                                                          | 


### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are: 

* Client
* Address
* Property
* Advertisement
* AuthFacade

Other software classes (i.e. Pure Fabrication) identified: 

* PublishUI
* PublishController
* ClientRepository
* AddressRepository
* PropertyRepository
* AdvertisementRepository
* EmployeeRepository


## 3.2. Sequence Diagram (SD)

### Alternative 1 - Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/us002-sequence-diagram-full.svg)

### Alternative 2 - Split Diagram

This diagram shows the same sequence of interactions between the classes involved in the realization of this user story, but it is split in partial diagrams to better illustrate the interactions between the classes.

It uses interaction ocurrence.

![Sequence Diagram - split](svg/us002-sequence-diagram-split.svg)

**Get Client By Email**

![Sequence Diagram - Partial - Get Client By Email](svg/us002-sequence-diagram-partial-get-client-by-email.svg)

**Create Address**

![Sequence Diagram - Partial - Create Address](svg/us002-sequence-diagram-partial-create-address.svg)

**Create Property**

![Sequence Diagram - Partial - Create Property](svg/us002-sequence-diagram-partial-create-property.svg)

**Create Residence**

![Sequence Diagram - Partial - Create Residence](svg/us002-sequence-diagram-partial-create-residence.svg)

**Create House**

![Sequence Diagram - Partial - Create House](svg/us002-sequence-diagram-partial-create-house.svg)

**Create Advertisement**

![Sequence Diagram - Partial - Create Advertisement](svg/us002-sequence-diagram-partial-create-advertisement.svg)

**Get User's Email**

![Sequence Diagram - Partial - Create Advertisement](svg/us002-sequence-diagram-partial-get-user-email.svg)

**Get User's Name**

![Sequence Diagram - Partial - Create Advertisement](svg/us002-sequence-diagram-partial-get-user-name.svg)

**Get User's Phone Number**

![Sequence Diagram - Partial - Create Advertisement](svg/us002-sequence-diagram-partial-get-user-phone-number.svg)

**Get Owner's Name**

![Sequence Diagram - Partial - Create Advertisement](svg/us002-sequence-diagram-partial-get-owners-name.svg)

**Get Owner's Phone Number**

![Sequence Diagram - Partial - Create Advertisement](svg/us002-sequence-diagram-partial-get-owners-phone-number.svg)

**Send Message**

![Sequence Diagram - Partial - Send Message](svg/us002-sequence-diagram-partial-send-message.svg)

## 3.3. Class Diagram (CD)

![Class Diagram](svg/us002-class-diagram.svg)