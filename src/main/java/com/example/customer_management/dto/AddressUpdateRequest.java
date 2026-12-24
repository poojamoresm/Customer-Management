package com.example.customer_management.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AddressUpdateRequest {

    private Long addressId;
    private String addressType;
    private String street;
    private String city;
    private String state;
    private String pincode;

}
