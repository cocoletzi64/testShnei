package com.mx.customerapi.exception.customer;

public class CustomerException extends RuntimeException{
    public CustomerException(Long id) {
        super("Customer with id " + id + " not found");
    }
}
