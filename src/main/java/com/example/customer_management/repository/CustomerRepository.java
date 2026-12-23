package com.example.customer_management.repository;

import com.example.customer_management.dto.CustomerResponse;
import com.example.customer_management.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long> {

    List<Customer> findCustomerByStatus(String status);
}
