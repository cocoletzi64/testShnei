package com.mx.customerapi.service;

import com.mx.customerapi.dto.AddressDto;
import com.mx.customerapi.dto.CustomerDto;
import com.mx.customerapi.exception.customer.CustomerException;
import com.mx.customerapi.producer.CustomerProducer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.RowMapper;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceTest {
    @Mock
    private JdbcTemplate jdbcTemplate;

    @Mock
    private CustomerProducer customerProducer;

    @InjectMocks
    private CustomerService customerService;


    @Test
    public void testCustomerService() {
        //Arrange
        List<CustomerDto> customers = List.of(
                new CustomerDto(1L, "Erick", "Santillan", 15, 8,
                        1998, "erick@test.com",
                        new AddressDto("123", "Juarez", "CDMX", "CDMX",
                                "Mexico"
                        )
                ),
                new CustomerDto(2L, "Juan", "Perez", 20, 5,
                        1995, "juan@test.com",
                        new AddressDto("456", "Reforma", "Monterrey", "NL",
                                "Mexico"
                        )
                )
        );
        when(
                jdbcTemplate.query(
                        anyString(),
                        any(PreparedStatementSetter.class),
                        any(RowMapper.class)                )
        ).thenReturn(customers);

        //Act

        List<CustomerDto> result =customerService.getCustomers(0,10);

        //Assert
        assertEquals(1L, result.get(0).customerId());
        assertEquals("Erick", result.get(0).firstName());
        assertEquals("Santillan", result.get(0).lastName());
        assertEquals("CDMX", result.get(0).addressDto().city());
        assertTrue(result.size()>1);
    }

    @Test
    public void getCustomer() {
        //Arrange
        CustomerDto customerDto=new CustomerDto(
                1L, "Erick", "Santillan", 15, 8,
                1998, "erick@test.com",
                new AddressDto("123", "Juarez", "CDMX", "CDMX",
                        "Mexico"
                )
        );

        when(jdbcTemplate.queryForObject(
                anyString(),
                any(Object[].class),
                any(RowMapper.class)
        )).thenReturn(customerDto);

        //Act
        CustomerDto result=customerService.getCustomer(1L);

        //Assert
        assertEquals(1L,result.customerId());
        assertEquals("Erick", result.firstName());
        verify(customerProducer).sendCustomer(customerDto);
    }

    @Test
    public void idCustomerValidation() {
        //Arrange
        when(jdbcTemplate.queryForObject(
                anyString(),
                any(Object[].class),
                any(RowMapper.class)
        )).thenThrow(new EmptyResultDataAccessException(1));

        //Assert
        assertThrows(CustomerException.class, () -> customerService.getCustomer(1L));
    }


}

