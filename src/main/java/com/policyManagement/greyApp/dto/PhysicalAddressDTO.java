package com.policyManagement.greyApp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class PhysicalAddressDTO {
    private String streetName;
    private String number;
    private String city;
    private String state;
    private String country;
}
