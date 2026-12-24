package com.example.customer_management.service;

import com.example.customer_management.dto.CustomerRequest;
import com.example.customer_management.dto.CustomerResponse;
import com.example.customer_management.dto.CustomerUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;


public interface CustomerService {

    CustomerResponse getCustomerById(Long customerId);
    CustomerResponse addCustomer(CustomerRequest request);
    CustomerResponse updateCustomer(Long customerId, CustomerRequest request);
    void deleteCustomer(Long customerId);
    Page<CustomerResponse> getAllCustomers(Pageable pageable);

    //filter customer by status
    List<CustomerResponse> getCustomerByStatus(String status);

    CustomerResponse updateCustomer(Long customerId,CustomerUpdateRequest request);
    Page<CustomerResponse> searchCustomer(String keyword,Pageable pageable);

}
