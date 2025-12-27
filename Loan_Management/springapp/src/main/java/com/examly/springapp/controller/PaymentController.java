
package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Payment;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @PostMapping(consumes = "application/json")
    public ResponseEntity<Payment> createPayment(@RequestBody Payment payment) {
        return new ResponseEntity<>(payment, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getAllPayments() {
        return new ResponseEntity<>(HttpStatus.OK);
    }
}

