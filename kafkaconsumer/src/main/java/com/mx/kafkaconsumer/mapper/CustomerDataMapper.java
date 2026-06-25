package com.mx.kafkaconsumer.mapper;
import com.mx.kafkaconsumer.model.CustomerData;
import com.mx.kafkaconsumer.reponse.mongo.CustomerMongoResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerDataMapper {

    @Mapping(source = "addressData", target = "addressData")
    CustomerMongoResponse toResponse(CustomerData customerData);

}
