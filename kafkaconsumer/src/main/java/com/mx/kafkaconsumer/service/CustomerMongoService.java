package com.mx.kafkaconsumer.service;


import com.mx.kafkaconsumer.dto.mongo.CustomerMongoDto;
import com.mx.kafkaconsumer.repository.ICustomerReposiotry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerMongoService implements ICustomerMongoService {

    private final ICustomerReposiotry repository;

    public List<CustomerMongoDto> getCustomersMongo(){

        log.info("Starting process getCustomersMongo");

        List <CustomerMongoDto> listCustomersMongo = repository.findAll();

        log.info("Ending process getCustomersMongo");

        return listCustomersMongo;
    }
}
