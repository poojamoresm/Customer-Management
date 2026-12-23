package com.example.customer_management.service;

import com.example.customer_management.dto.CustomerRequest;
import com.example.customer_management.dto.CustomerResponse;
import com.example.customer_management.dto.CustomerUpdateRequest;
import com.example.customer_management.entity.Customer;
import com.example.customer_management.exception.CustomerNotFoundException;
import com.example.customer_management.repository.CustomerRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerServiceImpl implements CustomerService{

    private final CustomerRepository repository;

    public CustomerServiceImpl(CustomerRepository repository) {
        this.repository = repository;
    }


    //Step 1: Retrieve the customer entity from the database using the provided ID, convert it to a CustomerResponse DTO, and return it.
    @Override
    public CustomerResponse getCustomerById(Long id) {

        //Step1:- Retrieve the customer entity from the database using the provided ID
        Customer customer = repository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found with id: " + id));

       //Step2:- Create a CustomerResponse object and convert entity (Customer) to DTO (CustomerResponse)
        CustomerResponse response = new CustomerResponse(
                customer.getCustomerId(),
                customer.getCustomerName(),
                customer.getEmail(),
                customer.getStatus(),
                customer.getAccountNumber()
        );
        //Step3:- Return the DTO (CustomerResponse) object
        return  response;
    }

    //Step 1: Convert the CustomerRequest DTO to a Customer entity, save it to the database, and then convert the saved entity back to a CustomerResponse DTO to return.
    @Override
    public CustomerResponse addCustomer(CustomerRequest request) {

        //Step 1: convert the CustomerRequest DTO to a Customer entity
        Customer customer = new Customer();
        customer.setCustomerName(request.getCustomerName());
        customer.setEmail(request.getEmail());
        customer.setStatus(request.getStatus());
        customer.setAccountNumber(request.getAccountNumber());

        //Step 2: Save the Customer entity to the database
        Customer savedCustomer = repository.save(customer);

        //Step 3: Convert the saved Customer entity back to a CustomerResponse DTO
        CustomerResponse response = new CustomerResponse(
                savedCustomer.getCustomerId(),
                savedCustomer.getCustomerName(),
                savedCustomer.getEmail(),
                savedCustomer.getStatus(),
                savedCustomer.getAccountNumber()
        );
        //Step 4: Return the CustomerResponse DTO
        return response;
    }

    //Step 1: Retrieve the existing Customer entity from the database using the provided customerId and update its fields with the values from the CustomerRequest DTO. Then save the updated entity back to the database and return a CustomerResponse DTO.
    @Override
    public CustomerResponse updateCustomer(Long customerId, CustomerRequest request) {
        //Step 1: Retrieve the existing Customer entity from the database using the provided customerId
        Customer customer = repository.findById(customerId)
                //Step 2: If the customer is not found, throw a CustomerNotFoundException with a message indicating the customerId
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found with id: " + customerId));

        //Step 3: Update the fields of the existing Customer entity with the values from the CustomerRequest DTO
        customer.setCustomerName(request.getCustomerName());
        customer.setEmail(request.getEmail());
        customer.setStatus(request.getStatus());
        customer.setAccountNumber(request.getAccountNumber());

        //Step 4: Save the updated Customer entity back to the database
        Customer updatedCustomer = repository.save(customer);

        //Step 5: Convert the updated Customer entity to a CustomerResponse DTO
        CustomerResponse response = new CustomerResponse(
                updatedCustomer.getCustomerId(),
                updatedCustomer.getCustomerName(),
                updatedCustomer.getEmail(),
                updatedCustomer.getStatus(),
                updatedCustomer.getAccountNumber()
        );
        //Step 6: Return the CustomerResponse DTO
        return response;
    }


    @Override
    public String deleteCustomer(Long customerId) {
        Customer customer =repository.findById(customerId).orElseThrow(() -> new CustomerNotFoundException("Customer not found with id: " + customerId));

         repository.delete(customer);
        return "Customer is deleted successfully with id: " + customerId;
    }
    //Step
    @Override
    public Page<CustomerResponse> getAllCustomers(Pageable pageable) {
       Page<Customer> customer = repository.findAll(pageable);

      return customer.map( customer1 ->
              new CustomerResponse(
                      customer1.getCustomerId(),
                      customer1.getCustomerName(),
                      customer1.getEmail(),
                      customer1.getStatus(),
                      customer1.getAccountNumber()
              ));
    }

    //Step 1: Retrieve a list of Customer entities from the database that match the provided status, convert each entity to a CustomerResponse DTO, and return the list of DTOs.
    @Override
    public List<CustomerResponse> getCustomerByStatus(String status) {
       List<Customer> customer = repository.findCustomerByStatus(status);

    return customer.stream()
               .map(custStatus -> new CustomerResponse(
                       custStatus.getCustomerId(),
                          custStatus.getCustomerName(),
                          custStatus.getEmail(),
                          custStatus.getStatus(),
                          custStatus.getAccountNumber()
               )).collect(Collectors.toList());
    }

    @Override
    public CustomerResponse updateCustomer(Long customerId, CustomerUpdateRequest request) {
       Customer customer = repository.findById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found with id: " + customerId));
       if(request.getCustomerName() != null && !request.getCustomerName().isBlank()) {
           customer.setCustomerName(request.getCustomerName());
       }
       if(request.getStatus() != null && !request.getStatus().isBlank()) {
       customer.setStatus(request.getStatus());}

       if(request.getEmail() != null && !request.getEmail().isBlank()) {
           customer.setEmail(request.getEmail());
       }
       if(request.getAccountNumber() != null && !request.getAccountNumber().isBlank()) {
           customer.setAccountNumber(request.getAccountNumber());
       }

       Customer updatedCustomer = repository.save(customer);

         return new CustomerResponse(
                    updatedCustomer.getCustomerId(),
                    updatedCustomer.getCustomerName(),
                    updatedCustomer.getEmail(),
                    updatedCustomer.getStatus(),
                    updatedCustomer.getAccountNumber()
                 );
    }

}
