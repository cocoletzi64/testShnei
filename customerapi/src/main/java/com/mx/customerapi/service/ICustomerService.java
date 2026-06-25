package com.mx.customerapi.service;

import com.mx.customerapi.dto.CustomerDto;
import com.mx.customerapi.model.Customer;
import com.mx.customerapi.response.CustomerResponse;

import java.util.List;

public interface ICustomerService {
    public List<String> getAllCustomersNames();
    public List<CustomerResponse> getCustomers(int page, int size);
    public CustomerDto getCustomer(Long id);
}
