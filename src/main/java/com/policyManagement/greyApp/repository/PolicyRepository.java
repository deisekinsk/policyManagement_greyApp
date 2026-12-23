package com.policyManagement.greyApp.repository;

import com.policyManagement.greyApp.dto.PolicyResponseDTO;
import com.policyManagement.greyApp.entity.Policy;
import com.policyManagement.greyApp.mapper.PolicyMapper;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PolicyRepository
        extends JpaRepository <Policy, UUID> {

        boolean existsByPolicyNumber(String policyNumber);


}
