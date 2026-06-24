package com.mx.kafkaconsumer.controller;

import com.mx.kafkaconsumer.dto.mongo.CustomerMongoDto;
import com.mx.kafkaconsumer.service.CustomerMongoService;
import com.mx.kafkaconsumer.service.ICustomerMongoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CustomerController {

    private final ICustomerMongoService customerMongoService;

    @GetMapping("/api/customers/mongo")
    public List<CustomerMongoDto> getCustomers(){
        return customerMongoService.getCustomersMongo();
    }
}
