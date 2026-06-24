package com.mx.customerapi.producer;

import com.mx.customerapi.dto.CustomerDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerProducer {
    private final KafkaTemplate<String, CustomerDto> kafkaTemplate;

    public void sendCustomer(CustomerDto customerDto) {
        kafkaTemplate.send("customer-topic", customerDto);
        log.info("Customer sent to topic");
    }
}
