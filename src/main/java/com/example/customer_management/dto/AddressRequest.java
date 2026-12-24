package com.example.customer_management.dto;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AddressRequest {

    private String addressType;
    private String street;
    private String city;
    private String state;
    private String pincode;

}
