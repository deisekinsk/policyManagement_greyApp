package com.policyManagement.greyApp.dto;

import com.policyManagement.greyApp.entity.Customer;
import com.policyManagement.greyApp.entity.PolicyStatus;
import com.policyManagement.greyApp.entity.PolicyType;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PolicyResponseDTO {
    private String policyNumber;
    private UUID policyID;
    private BigDecimal policyValue;
    private BigDecimal policyAward;
    private LocalDate effectiveDate;
    private LocalDate expiryDate;
    private PolicyType policyType;
    private PolicyStatus policyStatus;

    private CustomerResponseDTO customerResponseDTO;
}
