package com.mx.customerapi.controller;

import com.mx.customerapi.dto.CustomerDto;
import com.mx.customerapi.response.CustomerResponse;
import com.mx.customerapi.service.ICustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/customers")
public class CustomerController {
    private final ICustomerService customerService;


    @GetMapping ("/prueba")
    public List<String> getAllCustomersNames(){
        return customerService.getAllCustomersNames();
    }

    @GetMapping
    public List<CustomerResponse> getAllCustomers(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size){
        return customerService.getCustomers( page, size);
    }
    @GetMapping("/fetch/{id}")
    public CustomerDto getAllCustomers(@PathVariable Long id){
        return customerService.getCustomer(id);
    }

}
