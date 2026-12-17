//package com.example.Banking_System.controller;
//
//import com.example.Banking_System.dto.CustomerRequest;
//import com.example.Banking_System.dto.CustomerRespone;
//import com.example.Banking_System.service.CustomerService;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/customers")
//public class CustomerController {
//
//    private final CustomerService customerService;
//
//    public CustomerController(CustomerService customerService) {
//        this.customerService = customerService;
//    }
//
//    @PostMapping
//    public CustomerRespone createCustomer(@RequestBody CustomerRequest customerRequest) {
//        return customerService.createCustomer(customerRequest);
//    }
//
//    @GetMapping
//    public List<CustomerRespone> getAll() {
//        return customerService.getAllCustomer();
//    }
//
//    @GetMapping("/{id}")
//    public CustomerRespone findById(@PathVariable Long id) {
//        return customerService.getCustomerById(id);
//    }
//
//    @PutMapping("/{id}")
//    public CustomerRespone updateAccount(@PathVariable Long id, @RequestBody CustomerRequest customerRequest) {
//        return customerService.updateCustomer(id, customerRequest);
//    }
//
//    @DeleteMapping("/{id}")
//    public void deleteAccount(@PathVariable Long id) {
//        customerService.deleteCustomer(id);
//    }
//}
