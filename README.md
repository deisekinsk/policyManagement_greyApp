# Project Grey APP
## Objective: Insurance Policy Management - Design Patterns and Refactoring

### Project Structure

<img src="src/main/resources/static/greyAppData.png" width="450">

```text

Project design patterns
=======
│
├── creational
│   ├── builder  | Complex object construction |
│   ├── factory | Insurance object creation |
│   └── singleton
│
├── structural
│   ├── adapter  | External service integration |
│   └── facade  | Simplifies policy issuance workflow |
│
├── behavioral
│   ├── strategy | Premium calculation algorithms |
│   ├── observer | Event notification mechanism |
│   └── chain-of-responsibility | Validation pipeline |
│
└── refactoring
```
| Packages   | Responsibility | 
|------------|---------------|
| controller | Handles REST API requests |
| service    | Contains business logic |
| repository | Database access layer |
| entity     | Domain and JPA entities |
| dto        | Request and response objects |
| exception  | Custom exception handling |

## Main Application Flow

```text
PolicyController
        ↓
PolicyService
        ↓
PolicyIssuanceFacade
        ↓
CPFValidator
        ↓
PremiumCalculationStrategy
        ↓
PolicyRepository
```
### Expected flow diagram

Mapper convert the object of RequestDTO to Policy; and to Policy to ResponseDTO.
![expected-flow-diagram.png.png](src/main/resources/static/expected-flow-diagram.png.png)

### Mantain Integrity flow diagram

![mantain-integrit-flow.png.png](src/main/resources/static/mantain-integrit-flow.png.png)

### Verify Customer flow

![verify-flow-customer.png.png](src/main/resources/static/verify-flow-customer.png.png)

### JPA relationship

![JPA_relationship.png.png](src/main/resources/static/JPA_relationship.png.png)

### DTO to mapper

![DTO-to-Mapper.png.png](src/main/resources/static/DTO-to-Mapper.png.png)
