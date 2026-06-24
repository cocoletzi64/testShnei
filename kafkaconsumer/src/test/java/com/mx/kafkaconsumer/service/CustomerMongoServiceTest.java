package com.mx.kafkaconsumer.service;

import com.mx.kafkaconsumer.dto.AddressDto;
import com.mx.kafkaconsumer.dto.mongo.CustomerMongoDto;
import com.mx.kafkaconsumer.repository.ICustomerReposiotry;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CustomerMongoServiceTest {
    @Mock
    private ICustomerReposiotry repository;

    @InjectMocks
    private CustomerMongoService service;

    @Test
    public void getCustomersMongo() {
        // Arrange
        List<CustomerMongoDto> customers = List.of(
                new CustomerMongoDto(
                        1L,
                        "Erick",
                        "Santillan",
                        15,
                        8,
                        1998,
                        "erick@test.com",
                        new AddressDto("123", "Juarez", "CDMX", "CDMX", "Mexico"),
                        LocalDateTime.now()
                ),
                new CustomerMongoDto(
                        2L,
                        "Juan",
                        "Perez",
                        20,
                        5,
                        1995,
                        "juan@test.com",
                        new AddressDto("456", "Reforma", "Monterrey", "NL", "Mexico"),
                        LocalDateTime.now()
                )
        );

        when(repository.findAll()).thenReturn(customers);

        // Act
        List<CustomerMongoDto> result = service.getCustomersMongo();

        // Assert
        assertEquals(2, result.size());
        assertEquals("Erick", result.get(0).firstName());
        assertEquals("CDMX", result.get(0).addressDto().city());

        verify(repository).findAll();
    }
}
