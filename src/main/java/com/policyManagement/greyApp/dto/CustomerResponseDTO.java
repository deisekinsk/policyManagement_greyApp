package com.policyManagement.greyApp.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class CustomerResponseDTO {
    private String name;
    private String idCardNumber;
    private String email;
    private LocalDateTime registerDate;

    private PhysicalAddressDTO physicalAddressDTO;

}
