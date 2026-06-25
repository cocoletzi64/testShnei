package com.mx.kafkaconsumer.reponse.mongo;

import com.mx.kafkaconsumer.model.AddressData;
import java.time.LocalDateTime;


public record CustomerMongoResponse(Long customerId,
                                    String firstName,
                                    String lastName,
                                    Integer birthDay,
                                    Integer birthMonth,
                                    Integer birthYear,
                                    String email,
                                    AddressData addressData,
                                    LocalDateTime receivedAt) {
}
