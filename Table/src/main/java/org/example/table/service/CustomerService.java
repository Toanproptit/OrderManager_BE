package org.example.table.service;

import org.example.table.model.Customer;
import org.example.table.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    public List<Customer> findAll(){
        return customerRepository.findAll();
    }
    public Customer findById(Long id){
        return customerRepository.findById(id).orElse(null);
    }
    public Customer create(Customer customer){
        return customerRepository.save(customer);
    }
    public Customer update(Long id,Customer newCustomer){
        Customer oldCustomer = findById(id);
        oldCustomer.setName(newCustomer.getName());
        oldCustomer.setAddress(newCustomer.getAddress());
        oldCustomer.setEmail(newCustomer.getEmail());
        oldCustomer.setPhone(newCustomer.getPhone());
        return customerRepository.save(oldCustomer);
    }
    public void deleteById(Long id){
        customerRepository.deleteById(id);
    }

}
