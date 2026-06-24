package com.mx.customerapi.dto;

public record AddressDto(
        String streetNumber,
        String streetName,
        String city,
        String state,
        String country
) {
}
