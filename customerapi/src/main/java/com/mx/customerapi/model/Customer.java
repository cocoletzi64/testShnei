package com.mx.customerapi.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Customer {
    private Long customerSk;
    private String customerId;
    private String salutation;
    private String firstName;
    private String lastName;
    private String preferredCustomerFlag;
    private Integer birthDay;
    private Integer birthMonth;
    private Integer birthYear;
    private String birthCountry;
    private String login;
    private String emailAddress;
    private String lastReviewDate;
    private Long currentCdemoSk;
    private Long currentHdemoSk;
    private Long currentAddrSk;
    private Long firstShipToDateSk;
    private Long firstSalesDateSk;
    private Address address;
}