package com.example.LoginPages.Controller;

import com.example.LoginPages.Entity.Customer;

import com.example.LoginPages.Repository.StudentRepo;
import com.example.LoginPages.Service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;
    @Autowired
    private StudentRepo studentRepo;


    @PostMapping("/addCustomer")
    public ResponseEntity<?> postDetails(@Valid @RequestBody Customer customer, BindingResult result) {

        if (result.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            result.getFieldErrors().forEach(error -> {
                if (error.getField().equals("userName")) {
                    errors.put("userName", error.getDefaultMessage());
                } else if (error.getField().equals("emailID")) {
                    errors.put("emailID", error.getDefaultMessage());
                } else if (error.getField().equals("mobileNumber")) {
                    errors.put("mobileNumber", error.getDefaultMessage());
                } else if (error.getField().equals("password")) {
                    errors.put("password", error.getDefaultMessage());
                } else if (error.getField().equals("confirmPassword")) {
                    errors.put("confirmPassword", error.getDefaultMessage());
                } else {
                    errors.put(error.getField(), error.getDefaultMessage());
                }
            });
            if (!errors.isEmpty()) {
                return ResponseEntity.badRequest().body(errors);
            }
        }


        try {
            Customer savedCustomer = studentService.registerCustomer(customer);
            return ResponseEntity.ok(savedCustomer);
        } catch (IllegalArgumentException e) {
            if (e.getMessage().contains("Username")) {
                return ResponseEntity.badRequest().body(Map.of("userName", e.getMessage()));
            } else if (e.getMessage().contains("Email ID")) {
                return ResponseEntity.badRequest().body(Map.of("emailID", e.getMessage()));
            } else if (e.getMessage().contains("Mobile Number")) {
                return ResponseEntity.badRequest().body(Map.of("mobileNumber", e.getMessage()));
            } else if (e.getMessage().contains("Password")) {
                return ResponseEntity.badRequest().body(Map.of("password", e.getMessage()));
            } else if (e.getMessage().contains("Confirm Password")) {
                return ResponseEntity.badRequest().body(Map.of("confirmPassword", e.getMessage()));
            }
            throw e; // let other errors bubble up
        }
    }

    // ✅ GET - Get all customers
    @GetMapping("/customers")
    public ResponseEntity<List<Customer>> getAllCustomers() {
        List<Customer> customers = studentService.getAllCustomers();
        return ResponseEntity.ok(customers);
    }

    // ✅ GET - Get customer by ID
    @GetMapping("/customersOne/{id}")
    public ResponseEntity<?> getCustomerById(@PathVariable int id) {
        try {
            Customer customer = studentService.getCustomerById(id);
            return ResponseEntity.ok(customer);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }


    // ✅ DELETE - Delete customer by ID
    @DeleteMapping("/customers/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable int id) {
        try {
            studentService.deleteCustomer(id);
            return ResponseEntity.ok(Map.of("message", "Customer deleted successfully"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

        @PutMapping("/customersPut/{id}")
    public ResponseEntity<?> updateCustomer(@PathVariable int id, @Valid @RequestBody Customer customer) {
        try {
            Customer updatedCustomer = studentService.updateCustomer(id, customer);
            return ResponseEntity.ok(updatedCustomer);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

}

