package com.policyManagement.greyApp.controller;

import com.policyManagement.greyApp.dto.PolicyRequestDTO;
import com.policyManagement.greyApp.dto.PolicyResponseDTO;
import com.policyManagement.greyApp.service.PolicyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/policies")
@RequiredArgsConstructor

public class PolicyController {

        private final PolicyService policyService;

        @PostMapping
        public PolicyResponseDTO create (
                @RequestBody PolicyRequestDTO policyRequestDTO){

            return policyService.createPolicy((policyRequestDTO));
        }

        @GetMapping
        public List<PolicyResponseDTO> getAllPolicies(){
            return policyService.getAllPolicies();
        }

        @PutMapping("/{policyID}")
        public PolicyResponseDTO updatePolicy(
                @PathVariable UUID policyID,
                @RequestBody PolicyRequestDTO policyRequestDTO){

            return policyService.updatePolicy(
                  policyID,
                  policyRequestDTO
          );
        }

        @DeleteMapping("/{policyID}")
        public ResponseEntity<Void> deletePolicy(
                @PathVariable UUID policyID) {
            policyService.deletePolicy(policyID);

            return ResponseEntity.noContent().build();
        }
}
