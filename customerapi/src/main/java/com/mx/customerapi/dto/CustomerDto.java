package com.mx.customerapi.dto;

public record CustomerDto(Long customerId,
                          String firstName,
                          String lastName,
                          Integer birthDay,
                          Integer birthMonth,
                          Integer birthYear,
                          String email,
                          AddressDto addressDto) {
}
