package com.mx.kafkaconsumer.service;

//import com.mx.kafkaconsumer.dto.mongo.CustomerMongoDto;
import com.mx.kafkaconsumer.reponse.mongo.CustomerMongoResponse;

import java.util.List;

public interface ICustomerMongoService {

    public List<CustomerMongoResponse> getCustomersMongo();

}
