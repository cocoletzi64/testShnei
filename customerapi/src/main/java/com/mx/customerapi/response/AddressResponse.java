package com.mx.customerapi.response;

public record AddressResponse (
        Long addressSk,
        String addressId,
        String streetNumber,
        String streetName,
        String streetType,
        String suiteNumber,
        String city,
        String county,
        String state,
        String zip,
        String country,
        Double gmtOffset,
        String locationType){
}
