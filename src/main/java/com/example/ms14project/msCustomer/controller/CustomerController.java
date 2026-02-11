package com.example.ms14project.msCustomer.controller;

import com.example.ms14project.msCustomer.dto.CustomerDto;
import com.example.ms14project.msCustomer.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.NO_CONTENT;

@RestController
@RequestMapping("/v1/customers")
@RequiredArgsConstructor
public class CustomerController {
    public final CustomerService customerService;

    @GetMapping
    public List<CustomerDto> getAllCustomers(){
      return customerService.getAllCustomers();
    }

    @PostMapping
    @ResponseStatus(CREATED)
    public void addCustomer(@RequestBody CustomerDto customerDto){
        customerService.addCustomer(customerDto);
        System.out.println("Customer added: " + customerDto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public void updateCustomer(@PathVariable Integer id, @RequestBody CustomerDto customerDto){
        customerService.updateCustomer(id, customerDto);
    }

    @GetMapping("/{id}")
    public CustomerDto getCustomerById(@PathVariable Integer id){
        return customerService.getCustomerById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public void deleteCustomer(@PathVariable Integer id){
        customerService.deleteCustomer(id);
    }
}
