package com.policyManagement.greyApp.mapper;

import com.policyManagement.greyApp.dto.PhysicalAddressDTO;
import com.policyManagement.greyApp.entity.PhysicalAddress;

/**
 * Persist from API (DTO) in a JPA
 * */

public class PhysicalAddressMapper {
     public static  PhysicalAddress toEntity(PhysicalAddressDTO dto) {
         return PhysicalAddress.builder()
                 .streetName(dto.getStreetName())
                 .number(dto.getNumber())
                 .city(dto.getCity())
                 .state(dto.getState())
                 .country(dto.getCountry())
                 .build();
     }

    public static PhysicalAddressDTO toDTO(PhysicalAddress address) {
         return new PhysicalAddressDTO(
                 address.getStreetName(),
                 address.getNumber(),
                 address.getCity(),
                 address.getState(),
                 address.getCountry()

         );
    }
}
