package com.policyManagement.greyApp.service;

import com.policyManagement.greyApp.dto.CustomerRequestDTO;
import com.policyManagement.greyApp.dto.PolicyRequestDTO;
import com.policyManagement.greyApp.dto.PolicyResponseDTO;
import com.policyManagement.greyApp.entity.Customer;
import com.policyManagement.greyApp.entity.Policy;
import com.policyManagement.greyApp.mapper.CustomerMapper;
import com.policyManagement.greyApp.mapper.PolicyMapper;
import com.policyManagement.greyApp.repository.CustomerRepository;
import com.policyManagement.greyApp.repository.PolicyRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PolicyService {

    private final PolicyRepository policyRepository;
    private final CustomerRepository customerRepository;

    @Transactional
    public PolicyResponseDTO createPolicy
            (final PolicyRequestDTO policyRequestDTO){

        if(policyRepository.existsByPolicyNumber(
                policyRequestDTO.getPolicyNumber())){

            throw new IllegalArgumentException(
                    String.format("ERRO: %s !", policyRequestDTO.getPolicyNumber()));
        }

        //local variable DTO to entity
        Customer customer = CustomerMapper.toEntity(
                policyRequestDTO.getCustomerRequestDTO()
        );

        //local variable save
        Customer savedCustomer = customerRepository.save(customer);

        //local variable DTO to entity
        Policy policy = PolicyMapper.toEntity(policyRequestDTO);

        //Set
        policy.setCustomer(savedCustomer);

        //saved
        Policy saved = policyRepository.save(policy);

        return PolicyMapper.toDTO(saved);

    }


}
