package com.mx.kafkaconsumer.service;


//import com.mx.kafkaconsumer.dto.mongo.CustomerMongoDto;
import com.mx.kafkaconsumer.mapper.CustomerDataMapper;
import com.mx.kafkaconsumer.model.CustomerData;
import com.mx.kafkaconsumer.reponse.mongo.CustomerMongoResponse;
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
    private final CustomerDataMapper customerDataMapper;

    public List<CustomerMongoResponse> getCustomersMongo(){

        log.info("Starting process getCustomersMongo");

        List <CustomerData> listCustomersMongo = repository.findAll();


        log.info("Ending process getCustomersMongo");


  List<CustomerMongoResponse> response=listCustomersMongo
          .stream()
          .map(customerDataMapper::toResponse)
          .toList();

        return response;
    }
}
