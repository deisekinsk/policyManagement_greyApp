package com.policyManagement.greyApp.mapper;

import com.policyManagement.greyApp.dto.CustomerRequestDTO;
import com.policyManagement.greyApp.dto.CustomerResponseDTO;
import com.policyManagement.greyApp.entity.Customer;
import com.policyManagement.greyApp.entity.PhysicalAddress;

public class CustomerMapper  {
    public static Customer toEntity(CustomerRequestDTO dto) {

        PhysicalAddress address = PhysicalAddressMapper.toEntity(
                dto.getAddressRequestDTO()
        );

        Customer customer = Customer.builder()
                .name(dto.getName())
                .idCardNumber(dto.getIdCardNumber())
                .email(dto.getEmail())
                .registerDate(dto.getRegisterDate())
                .physicalAddress(address)
                .build();

        address.setCustomer(customer);

        return customer;
    }

    public static CustomerResponseDTO toDTO(Customer customer){

        return CustomerResponseDTO.builder()
                .name(customer.getName())
                .idCardNumber(customer.getIdCardNumber())
                .email(customer.getEmail())
                .registerDate(customer.getRegisterDate())
                .physicalAddressDTO(
                        PhysicalAddressMapper.toDTO(customer.getPhysicalAddress())
                )
                .build();
    }

}
