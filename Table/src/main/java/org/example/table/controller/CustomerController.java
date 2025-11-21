package org.example.table.controller;


import org.example.table.model.Customer;
import org.example.table.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService customerService;
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public List<Customer> getAll(){
        return customerService.findAll();
    }

    @GetMapping("/{id}")
    public Customer getById(@PathVariable Long id){
        return customerService.findById(id);
    }

    @PostMapping
    public Customer save(@RequestBody Customer customer){
        return customerService.create(customer);
    }

    @PutMapping("/{id}")
    public Customer update(@PathVariable Long id,@RequestBody Customer customer){
        return customerService.update(id,customer);
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        customerService.deleteById(id);
        return "Customer deleted";
    }
}
