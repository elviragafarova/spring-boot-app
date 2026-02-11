package com.example.ms14project.msCustomer.service;

import com.example.ms14project.msCustomer.dto.CustomerDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {
    public List<CustomerDto> customerList = new ArrayList<>();

    public List<CustomerDto> getAllCustomers(){
        return customerList;
    }

    public void addCustomer(CustomerDto customerDto){
        customerList.add(customerDto);
    }

    public void updateCustomer(Integer id, CustomerDto customerDto){
        var customer = customerList.get(id);
        customer.setName(customerDto.getName());
        customer.setAge(customerDto.getAge());
    }

    public CustomerDto getCustomerById(Integer id){
        return customerList.get(id);
    }

    public void deleteCustomer(Integer id){
        customerList.remove(id);
    }

}
