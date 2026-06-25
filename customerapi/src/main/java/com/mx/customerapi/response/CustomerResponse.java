package com.mx.customerapi.response;

import com.mx.customerapi.model.Address;

public record CustomerResponse(
         Long customerSk,
         String customerId,
         String salutation,
         String firstName,
         String lastName,
         String preferredCustomerFlag,
         Integer birthDay,
         Integer birthMonth,
         Integer birthYear,
         String birthCountry,
         String login,
         String emailAddress,
         String lastReviewDate,
         Long currentCdemoSk,
         Long currentHdemoSk,
         Long currentAddrSk,
         Long firstShipToDateSk,
         Long firstSalesDateSk,
         AddressResponse addressResponse
         ) {
}
