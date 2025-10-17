package com.example.LoginPages.Service;

import com.example.LoginPages.Entity.Customer;
import com.example.LoginPages.Repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepo  studentRepo;

    public Customer registerCustomer(Customer customer) {
        if (studentRepo.existsByUserName(customer.getUserName())) {
            throw new IllegalArgumentException("Username already exists");
        }
        if (studentRepo.existsByEmailID(customer.getEmailID())) {
            throw new IllegalArgumentException("Email already exists");
        }
        if (studentRepo.existsByMobileNumber(customer.getMobileNumber())) {
            throw new IllegalArgumentException("Mobile number already exists");
        }

        return studentRepo.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return studentRepo.findAll();
    }

    public Customer getCustomerById(int id) {
        return studentRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found with ID: " + id));
    }


    public void deleteCustomer(int id) {
        if (!studentRepo.existsById(id)) {
            throw new IllegalArgumentException("Customer not found with ID: " + id);
        }
        studentRepo.deleteById(id);
    }

    public Customer updateCustomer(int id, Customer updatedData) {
        return studentRepo.findById(id).map(existingCustomer -> {
            // Update only the fields you want to change
            existingCustomer.setUserName(updatedData.getUserName());
            existingCustomer.setEmailID(updatedData.getEmailID());
            existingCustomer.setMobileNumber(updatedData.getMobileNumber());
            existingCustomer.setPassword(updatedData.getPassword());
            existingCustomer.setConfirmPassword(updatedData.getConfirmPassword());
            return studentRepo.save(existingCustomer);
        }).orElseThrow(() -> new IllegalArgumentException("Customer not found with ID: " + id));
    }
}

//    public Customer saveDetails(Customer customer){
//        return studentRepo.save(customer);
//
//    }
//}