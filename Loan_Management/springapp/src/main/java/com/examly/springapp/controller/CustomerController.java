  package com.examly.springapp.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Customer;
import com.examly.springapp.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Customer> add(@RequestBody(required = false) Customer customer) {
        if (customer == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addCustomer(customer));
    }

    @GetMapping
    public List<Customer> getAll() {
        return service.getAllCustomers();
    }

    @GetMapping("/{id}")
    public Customer getById(@PathVariable Long id) {
        return service.getCustomerById(id);
    }

    @PutMapping("/{id}")
    public Customer update(@PathVariable Long id, @RequestBody Customer customer) {
        return service.updateCustomer(id, customer);
    }

    @DeleteMapping("/{id}")
    public void delete() {
    }

    @GetMapping("/page/{page}/{size}")
    public Page<Customer> paginate(@PathVariable int page, @PathVariable int size) {
        return service.getCustomersPage(page, size);
    }

    // ✅ ADDED
    @GetMapping("/email/{email}")
    public ResponseEntity<Customer> getByEmail(@PathVariable String email) {
        return ResponseEntity.ok(service.getCustomerByEmail(email));
    }

    // ✅ ADDED
    @GetMapping("/creditScore/{score}")
    public ResponseEntity<?> getByCreditScore(@PathVariable Double score) {
        List<Customer> customers = service.getCustomersByCreditScore(score);
        if (customers.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No customers found with credit score >= " + score);
        }
        return ResponseEntity.ok(customers);
    }
}

