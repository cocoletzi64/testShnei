package com.mx.kafkaconsumer.dto.mongo;

import com.mx.kafkaconsumer.dto.AddressDto;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "customer_record")
public record CustomerMongoDto(Long customerId,
                               String firstName,
                               String lastName,
                               Integer birthDay,
                               Integer birthMonth,
                               Integer birthYear,
                               String email,
                               AddressDto addressDto,
                               LocalDateTime receivedAt) {
}
