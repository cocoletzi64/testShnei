package com.mx.customerapi.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Address {
    private Long addressSk;
    private String addressId;
    private String streetNumber;
    private String streetName;
    private String streetType;
    private String suiteNumber;
    private String city;
    private String county;
    private String state;
    private String zip;
    private String country;
    private Double gmtOffset;
    private String locationType;
}
