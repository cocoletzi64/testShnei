package com.mx.kafkaconsumer.controller;

import com.mx.kafkaconsumer.reponse.mongo.CustomerMongoResponse;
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
    public List<CustomerMongoResponse> getCustomers(){
        return customerMongoService.getCustomersMongo();
    }
}
