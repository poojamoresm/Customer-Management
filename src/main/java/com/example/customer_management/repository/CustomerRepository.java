package com.example.customer_management.repository;


import com.example.customer_management.entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long> {

    List<Customer> findCustomerByStatus(String status);
    Page<Customer> findCustomerByCustomerNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String customerName, String Email, Pageable pageable);
    boolean  existsByEmail(String email);
    boolean existsByAccountNumber(String accountNumber);
    boolean existsByEmailAndCustomerIdNot(String email, Long customerId);
    boolean existsByAccountNumberAndCustomerIdNot(String accountNumber, Long customerId);

    Page<Customer> findByStatus(String status, Pageable pageable);

    Optional<Customer> findByCustomerIdAndStatus(Long customerId, String status);
}
