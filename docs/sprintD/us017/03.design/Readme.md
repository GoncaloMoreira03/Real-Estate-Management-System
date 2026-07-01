# US 017 - To list all deals made

## 3. Design - User Story Realization 

### 3.1. Rationale

**SSD - Alternative 1 is adopted.**

| Interaction ID                                                                                     | Question: Which class is responsible for...   | Answer              | Justification (with patterns)                                                  |
|----------------------------------------------------------------------------------------------------|-----------------------------------------------|---------------------|--------------------------------------------------------------------------------|
| Step 1: want to list all deals made                                                                | ...interacting with the agent?                | ListDealsUI         | Pure Fabrication                                                               |
|                                                                                                    | ...coordinating the US?                       | ListDealsController | ListDealsController                                                            |
|                                                                                                    | ...knowing the purchase orders in the system? | OrderRepository     | Information Expert: Contains all purchase orders                               |
|                                                                                                    | ...ordering the list of algorithms?           | Algorithm           | High cohesion and low coupling                                                 |
|                                                                                                    | ...transforming a set of purchase orders?     | DealsMapper         | Low coupling: Mapper is responsible for transforming purchase orders into DTOs |
| Step 2: show sorting options (i.e. ascending or descending) by property area and ask to select one | ...displaying the sorting options?            | ListDealsUI         | Pure Fabrication                                                               |
| Step 3: select option                                                                              | ...saving the selected option?                | AlgorithmRepository | Information Expert: Knows all purchase orders                                  |
| Step 4: show sorting algorithms list (i.e. gnome sort and bubble sort) and ask to select one       | ...displaying the list of algorithms?         | ListDealsUI         | Pure Fabrication                                                               |
| Step 5: select option                                                                              | ...saving the selected option?                | AlgorithmRepository | Information Expert: Knows all purchase orders                                  |
|                                                                                                    | ...displaying the accept/decline options?     | ListDealsUI         | Pure Fabrication                                                               |
|                                                                                                    | ...saving the selected option?                | OrderRepository     | Information Expert: Knows all purchase orders                                  |
| Step 6: display sorted deals list and time of execution of the algorithm                           | ...informing operation success?               | ListDealsUI         | Pure Fabrication                                                               |

### Systematization

According to the taken rationale, the conceptual classes promoted to software classes are:

* NetworkManager

Other software classes (i.e. Pure Fabrication) identified:

* AlgorithmRepository
* Algorithm
* OrderRepository
* DealsMapper
* ListPurchasesSold

## 3.2. Sequence Diagram (SD)

### Alternative 1 - Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/us017-sequence-diagram-full.svg)

### Alternative 2 - Split Diagram

This diagram shows the same sequence of interactions between the classes involved in the realization of this user story, but it is split in partial diagrams to better illustrate the interactions between the classes.

It uses interaction occurrence.

![Sequence Diagram - split](svg/us017-sequence-diagram-split.svg)

**Get Deals**

![Sequence Diagram - Partial - Get Purchase Deals](svg/us017-sequence-diagram-partial-get-deals.svg)

**Get List By Gnome Sort**

![Sequence Diagram - Partial - Get List By Gnome Sort](svg/us017-sequence-diagram-partial-get-list-gnome-sort.svg)

**Get List By Bubble Sort**

![Sequence Diagram - Partial - Get List By Bubble Sort](svg/us017-sequence-diagram-partial-get-list-bubble-sort.svg)

## 3.3. Class Diagram (CD)

![Class Diagram](svg/us017-class-diagram.svg)