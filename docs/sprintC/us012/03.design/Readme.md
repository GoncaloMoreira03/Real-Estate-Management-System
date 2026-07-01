# US 012 - To import information from a legacy system

## 3. Design - User Story Realization 

### 3.1. Rationale

**SSD - Alternative 1 is adopted.**

| Interaction ID                                            | Question: Which class is responsible for...        | Answer                  | Justification (with patterns)                                                                         |
|:----------------------------------------------------------|:---------------------------------------------------|:------------------------|:------------------------------------------------------------------------------------------------------|
| Step 1: ask to import information from a legacy system 		 | ...interacting with the system administrator?      | LegacySystemUI          | Pure Fabrication                                                                                      |
| 			  		                                                   | ...coordinating the US?                            | LegacySystemController  | Controller                                                                                            |
| 			  		                                                   | ..knowing the advertisements lists in the system?  | AdvertisementRepository | Creator (Rule 1): AdvertisementRepository contains all the advertisements present in the system.      |
| 			  		                                                   | ...knowing the imported information in the system? | LegacySystemRepository  | Creator (Rule 1): LegacySystemRepository contains all the imported information present in the system. |
| Step 2: show files to import and ask to select one 		     | ...displaying the data? 							                    | LegacySystemUI          | Pure Fabrication                                                                                      |
| Step 3: select file 		                                    | ...saving the inputted data?                       | LegacySystemRepository  | IE: knows all its files                                                                               |
| Step 4: show data and ask for confirmation    		          | ...displaying a summary of submitted data?         | LegacySystemUI          | Pure Fabrication                                                                                      |
| Step 5: submit   		                                       | ...validating the data?                            | LegacySystemRepository  | IE: knows all its files                                                                               |
| Step 6: display operation success  		                     | ...informing operation success?                    | LegacySystemUI          | IE: is responsible for user interactions.                                                             |              


### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are: 

 * Advertisement

Other software classes (i.e. Pure Fabrication) identified: 

 * LegacySystemUI  
 * LegacySystemController
 * AdvertisementRepository
 * LegacySystemRepository


## 3.2. Sequence Diagram (SD)

### Alternative 1 - Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/us012-sequence-diagram-full.svg)

## 3.3. Class Diagram (CD)

![Class Diagram](svg/us012-class-diagram.svg)