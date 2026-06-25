package com.mx.kafkaconsumer.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AddressData {
    String streetNumber;
    String streetName;
    String city;
    String state;
    String country;
}
