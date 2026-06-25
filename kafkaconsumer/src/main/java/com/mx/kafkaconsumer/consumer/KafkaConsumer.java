package com.mx.kafkaconsumer.consumer;

import com.mx.kafkaconsumer.model.CustomerData;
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
    public void consume (CustomerData customerData) {

        log.info("Received CustomerDto: {}", customerData);

        try {
            CustomerData customer=new CustomerData();
            customer.setCustomerId(customerData.getCustomerId());
            customer.setFirstName(customerData.getFirstName());
            customer.setLastName(customerData.getLastName());
            customer.setBirthDay(customerData.getBirthDay());
            customer.setBirthMonth(customerData.getBirthMonth());
            customer.setBirthYear(customerData.getBirthYear());
            customer.setEmail(customerData.getEmail());
            customer.setAddressData(customerData.getAddressData());
            customer.setReceivedAt(LocalDateTime.now());

            repository.save(customer);

            log.info("Customer with id {} saved successfully", customer.getCustomerId());

        }catch (Exception e){
            log.error("error saving customer {}",customerData.getCustomerId(),e);
        }
    }

}
