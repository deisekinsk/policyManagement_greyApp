# Project Grey APP
## Objective: Insurance Policy Management - Design Patterns and Refactoring

### Project Structure

<img src="src/main/resources/static/greyAppData.png" width="450">

The GreyApp – Policy Management system follows the business workflow below:

1. **Customer Registration**
    - Register customer information.
    - Store personal details and physical address.

2. **Policy Creation**
    - Create an insurance policy associated with a registered customer.
    - Define policy number, premium value, coverage amount, effective date, expiry date, type, and status.

3. **Installment Generation**
    - Generate installments based on the policy premium.
    - Define installment amounts and due dates.

4. **Invoice Generation**
    - Generate an invoice for each installment.
    - Define invoice number, payment amount, and due date.

5. **Payment Processing**
    - Register payments associated with invoices.
    - Store payment dates, amounts, and transaction information.

6. **Payment Status Update**
    - Update invoice and installment statuses according to payment records.

7. **Policy Status Management**
    - Manage the policy lifecycle based on its effective dates and business rules.

## CRUD – Policy Management

| Operation | HTTP Method | Endpoint | Status |
|:---|:---:|:---|:---:|
| **Create** | `POST` | `/policies` | ✅ Tested |
| **Read All** | `GET` | `/policies` | ✅ Tested |
| **Read by ID** | `GET` | `/policies/{policyID}` | ✅ Tested |
| **Update** | `PUT` | `/policies/{policyID}` | ✅ Tested |
| **Delete** | `DELETE` | `/policies/{policyID}` | ✅ Tested |

## Main Application Flow

### Policy Creation Flow

```text
PolicyController
       |
       v
PolicyService
       |
       +----> PolicyRepository
       |          |
       |          +----> Check duplicate policy number
       |
       +----> CustomerMapper
       |          |
       |          v
       |      CustomerRepository
       |
       +----> PolicyMapper
       |          |
       |          v
       |      PolicyRepository
       |
       v
PolicyResponseDTO
```

### Policy CRUD Architecture

```text
Client (Postman)
       |
       v
PolicyController
       |
       v
PolicyService
       |
       +----> PolicyRepository
       |
       +----> PolicyMapper
       |
       +----> CustomerRepository
       |
       +----> CustomerMapper
       |
       v
PolicyResponseDTO
```

## Implemented Components

| Layer | Component | Responsibility |
|:---|:---|:---|
| Controller | `PolicyController` | Exposes REST endpoints |
| Service | `PolicyService` | Implements business operations |
| Repository | `PolicyRepository` | Policy persistence and queries |
| Repository | `CustomerRepository` | Customer persistence |
| Mapper | `PolicyMapper` | Converts Policy entities and DTOs |
| Mapper | `CustomerMapper` | Converts Customer entities and DTOs |
| Mapper | `PhysicalAddressMapper` | Converts PhysicalAddress entities and DTOs |
| DTO | `PolicyRequestDTO` | Receives policy data |
| DTO | `PolicyResponseDTO` | Returns policy data |
| Entity | `Policy` | Represents policy data |
| Entity | `Customer` | Represents customer data |
| Entity | `PhysicalAddress` | Represents customer address |



