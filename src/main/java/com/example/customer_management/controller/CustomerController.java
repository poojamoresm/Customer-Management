package com.example.customer_management.controller;

import com.example.customer_management.dto.CustomerRequest;
import com.example.customer_management.dto.CustomerResponse;
import com.example.customer_management.dto.CustomerUpdateRequest;
import com.example.customer_management.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("api/customer")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    // GET endpoint to retrieve a customer by ID
    @GetMapping("{customerId}")
    public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable Long customerId) {
        return ResponseEntity.ok(service.getCustomerById(customerId));
    }

    // POST endpoint to add a new customer
    @PostMapping("/addCustomer")
    public ResponseEntity<CustomerResponse> addCustomer(@Valid @RequestBody CustomerRequest request) {
        CustomerResponse response = service.addCustomer(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    // PUT endpoint to update an existing customer
    @PutMapping("/updateCustomer/{customerId}")
    public ResponseEntity<CustomerResponse> updateCustomer(@PathVariable Long customerId,
                                                          @Valid @RequestBody CustomerRequest request) {
        CustomerResponse response = service.updateCustomer(customerId, request);
        return ResponseEntity.ok(response);
    }

    //Delete endpoint to delete a customer by ID
    @DeleteMapping("/deleteCustomer/{customerId}")
    public void deleteCustomer(@PathVariable Long customerId) {
       // return ResponseEntity.ok(service.deleteCustomer(customerId));
        service.deleteCustomer(customerId);
    }

    //Get endpoint to retrieve all customers with pagination
    @GetMapping("/getAllCustomer")
    public ResponseEntity<Page<CustomerResponse>> getAllCustomer(Pageable page){
        Page<CustomerResponse> response =service.getAllCustomers(page);
        return ResponseEntity.ok(response);
    }

    //Get endpoint to retrieve customers by status
    @GetMapping("/getCustomerByStatus/{status}")
    public ResponseEntity<List<CustomerResponse>> getCustomerByStatus(@PathVariable String status){
        return ResponseEntity.ok(service.getCustomerByStatus(status));
    }

    @PatchMapping("/patchupdateCustomer/{customerId}")
    public ResponseEntity<CustomerResponse> updatecustomerRequest(@PathVariable Long customerId, @Valid @RequestBody CustomerUpdateRequest request){

        CustomerResponse response = service.updateCustomer(customerId, request);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/searchCustomer")
    public  ResponseEntity<Page<CustomerResponse>> searchCustomer(@RequestParam String keyword,Pageable pageable){
        Page<CustomerResponse> response = service.searchCustomer(keyword, pageable);
        return ResponseEntity.ok(response);
    }
}
