package com.example.customer_management.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

//this class is for update only specific fields of the customer
public class CustomerUpdateRequest {

    private String customerName;
    private String email;
    private String status;
    private String accountNumber;
    private List<AddressUpdateRequest> addressUpdateRequestList;

}
