package com.mx.kafkaconsumer.repository;

import com.mx.kafkaconsumer.dto.mongo.CustomerMongoDto;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICustomerReposiotry extends MongoRepository<CustomerMongoDto, String> {

}
