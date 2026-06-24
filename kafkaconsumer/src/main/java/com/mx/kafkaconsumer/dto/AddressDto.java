package com.mx.kafkaconsumer.dto;

public record AddressDto(
        String streetNumber,
        String streetName,
        String city,
        String state,
        String country
) {
}
