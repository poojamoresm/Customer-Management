package com.example.customer_management.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerResponse {

    private Long customerId;
    private String customerName;
    private String email;
    private String status;
    private String accountNumber;

   private List<AddressResponse> addressResponseList;
}
