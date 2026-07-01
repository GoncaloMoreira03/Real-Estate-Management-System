# US 018 - To analyse the deals made

## 3. Design - User Story Realization 

### 3.1. Rationale

**SSD - Alternative 1 is adopted.**

| Interaction ID                                                                                                                                                                                                           | Question: Which class is responsible for...    | Answer                 | Justification (with patterns)                                                            |
|:-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|:-----------------------------------------------|:-----------------------|:-----------------------------------------------------------------------------------------|
| Step 1: ask to analyse the deals (only sale of houses and apartments) made 		                                                                                                                                            | ...interacting with the store manager?         | AnalyseDealsUI         | Pure Fabrication                                                                         |
| 			  		                                                                                                                                                                                                                  | ...coordinating the US?                        | AnalyseDealsController | Controller                                                                               |
| 			  		                                                                                                                                                                                                                  | ... knowing the purchase orders in the system? | OrdersRepository       | Creator (Rule 1): OrderRepository contains all the purchase orders present in the system |
|                                                                                                                                                                                                                          | ... knowing the statistics in the system?      | StatisticsRepository   | Creator (Rule 1): StatisticsRepository contains all the statistics present in the system |
|                                                                                                                                                                                                                          | ...transforming a set of purchase orders?      | DealsMapper            | Low coupling: Mapper is responsible for transforming purchase orders into DTOs           |
| Step 2: show regression algorithms options (i.e. linear or multilinear regressions algorithms) and ask to select one  		                                                                                                 | ...displaying the data? 							                | AnalyseDealsUI         | Pure Fabrication                                                                         |
| Step 3: select option 		                                                                                                                                                                                                 | ...saving the selected data?                   | StatisticsRepository   | Information Expert: Knows all its purchase orders                                        |
| Step 4: show confidence level options (i.e. 90, 95 or 99) and ask to select one    		                                                                                                                                    | ...displaying the data?                        | AnalyseDealsUI         | Pure Fabrication                                                                         |
| Step 5: select option		                                                                                                                                                                                                  | ...saving the selected data?                   | StatisticsRepository   | Information Expert: Knows all its purchase orders                                        |
| Step 6: show independent variable options (i.e. property area (square feet), distance from the center (miles), the number of bedrooms, the number of bathrooms \nor number of parking spaces) and ask to select one   		 | ...displaying the data?                        | ManagerPurchaseOrderUI | Pure Fabrication                                                                         |              
| Step 7: select option                                                                                                                                                                                                    | ...saving the selected data?	                  | StatisticsRepository   | Information Expert: Knows all its statistics                                             | 
| Step 9: display statistics (i.e. forecast values, R(SLR), R2 and R2 adjusted, confidence intervals and hypothesis tests for regression coefficients and significance model with Anova)                                   | ...informing operation success?                | AnalyseDealsUI         | Pure Fabrication                                                                         |


### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are: 

 * DealDTO
 * Statistics

Other software classes (i.e. Pure Fabrication) identified: 

 * AnalyseDealsUI  
 * AnalyseDealsController
 * OrderRepository
 * StatisticsRepository
 * DealsMapper


## 3.2. Sequence Diagram (SD)

### Alternative 1 - Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/us018-sequence-diagram-full.svg)

### Alternative 2 - Split Diagram

This diagram shows the same sequence of interactions between the classes involved in the realization of this user story, but it is split in partial diagrams to better illustrate the interactions between the classes.

It uses interaction ocurrence.

![Sequence Diagram - split](svg/us018-sequence-diagram-split.svg)

**Get Deals**

![Sequence Diagram - Partial - Get Deals](svg/us018-sequence-diagram-partial-get-deals.svg)

**Calculate Simple Regression With Area**

![Sequence Diagram - Partial - Calculate Simple Regression With Area](svg/us018-sequence-diagram-partial-calculate-regression-area.svg)

**Calculate Simple Regression With Distance From Center**

![Sequence Diagram - Partial - Calculate Simple Regression With Distance From Center](svg/us018-sequence-diagram-partial-calculate-regression-distance.svg)

**Calculate Simple Regression With Bedrooms**

![Sequence Diagram - Partial - Calculate Simple Regression With Bedrooms](svg/us018-sequence-diagram-partial-calculate-regression-bedrooms.svg)

**Calculate Simple Regression With Bathrooms**

![Sequence Diagram - Partial - Calculate Simple Regression With Bathrooms](svg/us018-sequence-diagram-partial-calculate-regression-bathrooms.svg)

**Calculate Simple Regression With Parking Spaces**

![Sequence Diagram - Partial - Calculate Simple Regression With Parking Spaces](svg/us018-sequence-diagram-partial-calculate-regression-parking.svg)

**Calculate Multiple Regression**

![Sequence Diagram - Partial - Calculate Multiple Regression](svg/us018-sequence-diagram-partial-calculate-multilinear-regression.svg)

## 3.3. Class Diagram (CD)

![Class Diagram](svg/us018-class-diagram.svg)