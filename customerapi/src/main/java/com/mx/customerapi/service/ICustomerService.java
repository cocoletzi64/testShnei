package com.mx.customerapi.service;

import com.mx.customerapi.dto.CustomerDto;

import java.util.List;

public interface ICustomerService {
    public List<String> getAllCustomersNames();
    public List<CustomerDto> getCustomers(int page, int size);
    public CustomerDto getCustomer(Long id);
}
