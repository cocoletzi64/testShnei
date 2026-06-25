package com.mx.customerapi.mapper;

import com.mx.customerapi.model.Address;
import com.mx.customerapi.model.Customer;
import com.mx.customerapi.response.AddressResponse;
import com.mx.customerapi.response.CustomerResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    @Mapping(source = "address", target = "addressResponse")

    CustomerResponse toResponse(Customer customer);
    AddressResponse toAddressResponse(Address address);
}
