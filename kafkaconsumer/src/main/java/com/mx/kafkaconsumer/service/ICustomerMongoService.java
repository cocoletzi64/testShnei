package com.mx.kafkaconsumer.service;

import com.mx.kafkaconsumer.dto.mongo.CustomerMongoDto;

import java.util.List;

public interface ICustomerMongoService {

    public List<CustomerMongoDto> getCustomersMongo();

}
