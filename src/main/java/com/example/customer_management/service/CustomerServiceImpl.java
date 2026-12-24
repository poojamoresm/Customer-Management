package com.example.customer_management.service;

import com.example.customer_management.dto.*;
import com.example.customer_management.entity.Address;
import com.example.customer_management.entity.Customer;
import com.example.customer_management.exception.CustomerNotFoundException;
import com.example.customer_management.exception.DublicateCustomerException;
import com.example.customer_management.repository.CustomerRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerServiceImpl implements CustomerService{

    private final CustomerRepository repository;

    public CustomerServiceImpl(CustomerRepository repository) {
        this.repository = repository;
    }


    private CustomerResponse mapToCustomerResponse(Customer customer) {
        List<AddressResponse> addressResponses1 = new ArrayList<>();
        if(customer.getAddressList() != null) {
            for (Address address : customer.getAddressList()) {
                AddressResponse addressResponse = new AddressResponse(
                        address.getAddressType(),
                        address.getStreet(),
                        address.getCity(),
                        address.getState(),
                        address.getPincode()
                );
                addressResponses1.add(addressResponse);
            }
        }
        CustomerResponse response = new CustomerResponse();

        response.setCustomerId(customer.getCustomerId());
        response.setCustomerName(customer.getCustomerName());
        response.setEmail(customer.getEmail());
        response.setStatus(customer.getStatus());
        response.setAccountNumber(customer.getAccountNumber());
        response.setAddressResponseList(addressResponses1);
        return response;
    }

    //Step 1: Retrieve the customer entity from the database using the provided ID, convert it to a CustomerResponse DTO, and return it.
    @Override
    public CustomerResponse getCustomerById(Long id) {

        //Step1:- Retrieve the customer entity from the database using the provided ID
        Customer customer = repository.findByCustomerIdAndStatus(id,"ACTIVE")
                .orElseThrow(() -> new CustomerNotFoundException("Active Customer not found with id: " + id));
        //Step3:- Return the DTO (CustomerResponse) object
        return  mapToCustomerResponse(customer);
    }

    //Step 1: Convert the CustomerRequest DTO to a Customer entity, save it to the database, and then convert the saved entity back to a CustomerResponse DTO to return.
    @Transactional
    @Override
    public CustomerResponse addCustomer(CustomerRequest request) {

        //Step:- 1 check duplicate email and account number before saving the customer to the database
        if(repository.existsByEmail(request.getEmail()))
        {
            throw new DublicateCustomerException("Email already exists: " + request.getEmail());
        }

        if(repository.existsByAccountNumber(request.getAccountNumber()))
        {
            throw new DublicateCustomerException("Account number already exists: " + request.getAccountNumber());
        }

        //Step 2: convert the CustomerRequest DTO to a Customer entity
        Customer customer = new Customer();

        customer.setCustomerName(request.getCustomerName());
        customer.setEmail(request.getEmail());
        customer.setStatus(request.getStatus());
        customer.setAccountNumber(request.getAccountNumber());

      //Step 3: Create Address Objects
        List<Address> addresses = new ArrayList<>();
        if(request.getAddressRequestList() != null) {
            for (AddressRequest addressRequest : request.getAddressRequestList()) {
                Address address = new Address();
                address.setAddressType(addressRequest.getAddressType());
                address.setStreet(addressRequest.getStreet());
                address.setCity(addressRequest.getCity());
                address.setState(addressRequest.getState());
                address.setPincode(addressRequest.getPincode());
                // Set the customer reference in the Address entity
                address.setCustomer(customer);
                addresses.add(address);
            }
        }
        //Step 4:  Associate addresses with customer
       customer.setAddressList(addresses);

        //Step 5: Save the Customer and associated Address entities to the database using the repository
        Customer savedCustomer = repository.save(customer);

        //Step 7: Return the CustomerResponse DTO
        return mapToCustomerResponse(savedCustomer);
    }

    //Step 1: Retrieve the existing Customer entity from the database using the provided customerId and update its fields with the values from the CustomerRequest DTO. Then save the updated entity back to the database and return a CustomerResponse DTO.
    @Override
    public CustomerResponse updateCustomer(Long customerId, CustomerRequest request) {

        if(repository.existsByEmailAndCustomerIdNot(request.getEmail(),customerId))
        {
            throw new DublicateCustomerException("Email already exists: " + request.getEmail());
        }

        if(repository.existsByAccountNumberAndCustomerIdNot(request.getAccountNumber(),customerId))
        {
            throw new DublicateCustomerException("Account number already exists: " + request.getAccountNumber());
        }

        //Step 1: Retrieve the existing Customer entity from the database using the provided customerId
        Customer customer = repository.findById(customerId)
                //Step 2: If the customer is not found, throw a CustomerNotFoundException with a message indicating the customerId
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found with id: " + customerId));

        //Step 3: Update the fields of the existing Customer entity with the values from the CustomerRequest DTO
        customer.setCustomerName(request.getCustomerName());
        customer.setEmail(request.getEmail());
        customer.setStatus(request.getStatus());
        customer.setAccountNumber(request.getAccountNumber());



        if(request.getAddressRequestList() !=null){
            customer.getAddressList().clear();

            //List<Address> addresses = new ArrayList<>();
            for (AddressRequest addressRequest : request.getAddressRequestList()) {
                Address address = new Address();
                address.setAddressType(addressRequest.getAddressType());
                address.setStreet(addressRequest.getStreet());
                address.setCity(addressRequest.getCity());
                address.setState(addressRequest.getState());
                address.setPincode(addressRequest.getPincode());
                // Set the customer reference in the Address entity
                address.setCustomer(customer);
                customer.getAddressList().add(address);
            }
        }
        //Step 4: Save the updated Customer entity back to the database
        Customer updatedCustomer = repository.save(customer);

        //Step 5: Return the CustomerResponse DTO
        return mapToCustomerResponse(updatedCustomer);
    }


    @Override
    public void deleteCustomer(Long customerId) {
        Customer customer =repository.findById(customerId).orElseThrow(() ->
                new CustomerNotFoundException("Customer not found with id: " + customerId));
        customer.setStatus("INACTIVE");
        repository.save(customer);
    }

    @Override
    public Page<CustomerResponse> getAllCustomers(Pageable pageable) {
       //Page<Customer> customer = repository.findAll(pageable);
       Page<Customer> customer =repository.findByStatus("ACTIVE",pageable);
        return customer.map(this::mapToCustomerResponse);
    }

    //Step 1: Retrieve a list of Customer entities from the database that match the provided status, convert each entity to a CustomerResponse DTO, and return the list of DTOs.
    @Override
    public List<CustomerResponse> getCustomerByStatus(String status) {
       List<Customer> customer = repository.findCustomerByStatus(status);

        return customer.stream()
                .map(this::mapToCustomerResponse)
                .collect(Collectors.toList());


    }

    @Transactional
    @Override
    public CustomerResponse updateCustomer(Long customerId, CustomerUpdateRequest request) {
        if(repository.existsByEmailAndCustomerIdNot(request.getEmail(), customerId))
        {
            throw new DublicateCustomerException("Email already exists: " + request.getEmail());
        }

        if(repository.existsByAccountNumberAndCustomerIdNot(request.getAccountNumber(), customerId))
        {
            throw new DublicateCustomerException("Account number already exists: " + request.getAccountNumber());
        }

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

       if(request.getAddressUpdateRequestList() != null && !request.getAddressUpdateRequestList().isEmpty()) {

           for (AddressUpdateRequest addressUpdateRequest : request.getAddressUpdateRequestList()) {

               Address address = customer.getAddressList()
                               .stream()
                                       .filter(a->a.getAddressId()
                                               .equals(addressUpdateRequest.getAddressId()))
                                               .findFirst()
                                                       .orElseThrow(() ->new CustomerNotFoundException("Address not found with id: " + customerId));

               if(addressUpdateRequest.getAddressType() != null && !addressUpdateRequest.getAddressType().trim().isEmpty()) {
                   address.setAddressType(addressUpdateRequest.getAddressType());
               }
               if(addressUpdateRequest.getStreet() != null && !addressUpdateRequest.getStreet().trim().isEmpty()) {
                   address.setStreet(addressUpdateRequest.getStreet());
               }
               if(addressUpdateRequest.getCity() != null && !addressUpdateRequest.getCity().trim().isEmpty()) {
                   address.setCity(addressUpdateRequest.getCity());
               }
if(addressUpdateRequest.getState() != null && !addressUpdateRequest.getState().trim().isEmpty()) {
                   address.setState(addressUpdateRequest.getState());
               }
               if(addressUpdateRequest.getPincode() != null && !addressUpdateRequest.getPincode().trim().isEmpty()) {
                   address.setPincode(addressUpdateRequest.getPincode());
               }

           }
       }

       Customer updatedCustomer = repository.save(customer);

        return mapToCustomerResponse(updatedCustomer);

    }

    @Override
    public Page<CustomerResponse> searchCustomer(String keyword, Pageable pageable) {
       Page<Customer> customer = repository
               .findCustomerByCustomerNameContainingIgnoreCaseOrEmailContainingIgnoreCase(keyword,keyword,pageable);
       return customer.map(this::mapToCustomerResponse);

    }
}
