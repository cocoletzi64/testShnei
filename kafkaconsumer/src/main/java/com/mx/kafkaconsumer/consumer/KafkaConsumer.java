package com.mx.kafkaconsumer.consumer;

import com.mx.kafkaconsumer.dto.CustomerDto;
import com.mx.kafkaconsumer.dto.mongo.CustomerMongoDto;
import com.mx.kafkaconsumer.repository.ICustomerReposiotry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaConsumer {
    private final ICustomerReposiotry repository;

    @KafkaListener(
            topics = "customer-topic",
            groupId = "customer-group")
    public void consume(CustomerDto customerDto) {

        log.info("Received CustomerDto: {}", customerDto);

        try {
            CustomerMongoDto customerMongoDto =
                    new CustomerMongoDto(
                            customerDto.customerId(),
                            customerDto.firstName(),
                            customerDto.lastName(),
                            customerDto.birthDay(),
                            customerDto.birthMonth(),
                            customerDto.birthYear(),
                            customerDto.email(),
                            customerDto.addressDto(),
                            LocalDateTime.now()
                    );

            repository.save(customerMongoDto);

            log.info("Customer with id {} saved successfully", customerMongoDto.customerId());

        }catch (Exception e){
            log.error("error saving customer {}",customerDto.customerId(),e);
        }
    }

}
