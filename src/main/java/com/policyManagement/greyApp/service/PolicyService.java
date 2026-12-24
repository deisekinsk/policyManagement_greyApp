package com.policyManagement.greyApp.service;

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
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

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

        Policy policy = PolicyMapper.toEntity(
          policyRequestDTO,
          savedCustomer
        );

        //saved
        Policy saved = policyRepository.save(policy);

        return PolicyMapper.toDTO(saved);

    }

    public  List<PolicyResponseDTO> getAllPolicies(){
        return policyRepository.findAll()
                .stream()
                .map(PolicyMapper::toDTO)
                .toList();
    }

    public PolicyResponseDTO getPolicyById(UUID policyID){
        Policy policy = policyRepository.findById(policyID)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Policy not found: " + policyID
                ));
        return PolicyMapper.toDTO(policy);
    }

    @Transactional
    public PolicyResponseDTO updatePolicy(
            UUID policyID,
            PolicyRequestDTO policyRequestDTO
    ) {
        Policy existingPolicy = policyRepository.findById(policyID)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Policy not found | 404:error Not found" + policyID
                ));

        if (!existingPolicy.getPolicyNumber().equals(
                policyRequestDTO.getPolicyNumber())
                && policyRepository.existsByPolicyNumber(
                policyRequestDTO.getPolicyNumber())) {

            throw new IllegalArgumentException(
                    "Policy already exist | 409:error  Conflict"
            );
        }

        existingPolicy.setPolicyNumber(
                policyRequestDTO.getPolicyNumber());
        existingPolicy.setPolicyValue(
                policyRequestDTO.getPolicyValue());
        existingPolicy.setPolicyAward(
                policyRequestDTO.getPolicyAward());
        existingPolicy.setEffectiveDate(
                policyRequestDTO.getEffectiveDate());
        existingPolicy.setExpiryDate(
                policyRequestDTO.getExpiryDate());
        existingPolicy.setPolicyType(
                policyRequestDTO.getPolicyType());
        existingPolicy.setPolicyStatus(
                policyRequestDTO.getPolicyStatus());

        Policy updatePolicy = policyRepository.save(existingPolicy);

        return PolicyMapper.toDTO(updatePolicy);
    }

    @Transactional
    public void deletePolicy(UUID policyID){
        Policy policy = policyRepository.findById(policyID)
                .orElseThrow(()-> new IllegalArgumentException(
                        "Policy not found | 404 error Not found" + policyID
                ));
        policyRepository.delete(policy);
    }
}
