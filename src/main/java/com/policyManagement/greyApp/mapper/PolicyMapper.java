
package com.policyManagement.greyApp.mapper;

import com.policyManagement.greyApp.dto.PolicyRequestDTO;
import com.policyManagement.greyApp.dto.PolicyResponseDTO;
import com.policyManagement.greyApp.entity.Policy;
import com.policyManagement.greyApp.entity.Customer;

public class PolicyMapper {

    public static Policy toEntity(
            PolicyRequestDTO dto,
            Customer customer) {

//        Customer customer = CustomerMapper.toEntity(
//                dto.getCustomerRequestDTO()
//        );

        return Policy.builder()
                .policyNumber(dto.getPolicyNumber())
                .policyValue(dto.getPolicyValue())
                .policyAward(dto.getPolicyAward())
                .effectiveDate(dto.getEffectiveDate())
                .expiryDate(dto.getExpiryDate())
                .policyType(dto.getPolicyType())
                .policyStatus(dto.getPolicyStatus())
                .customer(customer)
                .build();
    }

    public static PolicyResponseDTO toDTO(Policy policy) {

        return PolicyResponseDTO.builder()
                .policyNumber(policy.getPolicyNumber())
                .policyID(policy.getPolicyID())
                .policyValue(policy.getPolicyValue())
                .policyAward(policy.getPolicyAward())
                .effectiveDate(policy.getEffectiveDate())
                .expiryDate(policy.getExpiryDate())
                .policyType(policy.getPolicyType())
                .policyStatus(policy.getPolicyStatus())
                .customerResponseDTO(
                        CustomerMapper.toDTO(policy.getCustomer())
                )
                .build();
    }
}
