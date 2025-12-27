 package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Customer;
import com.examly.springapp.repository.CustomerRepo;

@Service
public class CustomerService {

    private final CustomerRepo customerRepo;

    public CustomerService(CustomerRepo customerRepo) {
        this.customerRepo = customerRepo;
    }

    public Customer addCustomer(Customer customer) {
        return customerRepo.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepo.findAll();
    }

    public Customer getCustomerById(Long id) {
        return customerRepo.findById(id).orElse(null);
    }

    public Customer updateCustomer(Long id, Customer customer) {
        Customer existing = customerRepo.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setCustomerName(customer.getCustomerName());
        existing.setEmail(customer.getEmail());
        existing.setPhoneNumber(customer.getPhoneNumber());
        existing.setAddress(customer.getAddress());
        existing.setCreditScore(customer.getCreditScore());

        return customerRepo.save(existing);
    }

    public Page<Customer> getCustomersPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("customerId"));
        return customerRepo.findAll(pageable);
    }

    // ✅ ADDED
    public Customer getCustomerByEmail(String email) {
        return customerRepo.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found with email: " + email)
                );
    }

    // ✅ ADDED
    public List<Customer> getCustomersByCreditScore(Double score) {
        return customerRepo.findByCreditScoreGreaterThanEqual(score);
    }
}

