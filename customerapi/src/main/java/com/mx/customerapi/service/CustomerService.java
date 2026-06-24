package com.mx.customerapi.service;

import com.mx.customerapi.dto.AddressDto;
import com.mx.customerapi.dto.CustomerDto;
import com.mx.customerapi.exception.customer.CustomerException;
import com.mx.customerapi.producer.CustomerProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
@Slf4j
public class CustomerService implements ICustomerService{
    private final JdbcTemplate jdbcTemplate;
    private final CustomerProducer customerProducer;

    public List<String> getAllCustomersNames() {
        log.info("Starting process getAllCustomersNames");
        List<String> nombres = jdbcTemplate.query(
                """
                        SELECT C_FIRST_NAME
                        FROM SNOWFLAKE_SAMPLE_DATA.TPCDS_SF100TCL.CUSTOMER
                        LIMIT 10
                        """,
                (name, rowNum) -> name.getString("C_FIRST_NAME")
        );
        log.info("Finished process getAllCustomersNames");
        return nombres;
    }

    public List<CustomerDto> getCustomers(int page, int size) {
        log.info("Starting process getCustomers with parameters page{}, size{}", page, size);
        if (page < 0||size < 0) {
            log.warn("Invalid page number {} or size {}", page, size);
            throw new IllegalArgumentException("page and size must be greater than or equal to 0");
        }
        int offset=page*size;
        log.debug("offset:{}",offset);
        String listaCustomersQuery = """
            SELECT
                c.C_CUSTOMER_SK,
                c.C_FIRST_NAME,
                c.C_LAST_NAME,
                c.C_BIRTH_DAY,
                c.C_BIRTH_MONTH,
                c.C_BIRTH_YEAR,
                c.C_EMAIL_ADDRESS,
                a.CA_STREET_NUMBER,
                a.CA_STREET_NAME,
                a.CA_CITY,
                a.CA_STATE,
                a.CA_COUNTRY
            FROM SNOWFLAKE_SAMPLE_DATA.TPCDS_SF100TCL.CUSTOMER c
            INNER JOIN SNOWFLAKE_SAMPLE_DATA.TPCDS_SF100TCL.CUSTOMER_ADDRESS a
                ON c.C_CURRENT_ADDR_SK = a.CA_ADDRESS_SK
            LIMIT ?
            OFFSET ?
            """;
        log.debug("mapping list of customers");
        List<CustomerDto> listCustomerDto= jdbcTemplate.query(
                listaCustomersQuery, pagination -> {
                    pagination.setInt(1, size);
                    pagination.setInt(2, offset);
                },
                (customers, rowNum) -> new CustomerDto(
                        customers.getLong("C_CUSTOMER_SK"),
                        customers.getString("C_FIRST_NAME"),
                        customers.getString("C_LAST_NAME"),
                        customers.getInt("C_BIRTH_DAY"),
                        customers.getInt("C_BIRTH_MONTH"),
                        customers.getInt("C_BIRTH_YEAR"),
                        customers.getString("C_EMAIL_ADDRESS"),
                        new AddressDto(
                                customers.getString("CA_STREET_NUMBER"),
                                customers.getString("CA_STREET_NAME"),
                                customers.getString("CA_CITY"),
                                customers.getString("CA_STATE"),
                                customers.getString("CA_COUNTRY")
                        )
                )
        );
        log.info("Finished process getCustomers");
        return listCustomerDto;
    }


    public CustomerDto getCustomer(Long id) {
        log.info("Starting process getCustomer {}",id);
        try {
            String customerByIdQuery = """
                    SELECT
                        c.C_CUSTOMER_SK,
                        c.C_FIRST_NAME,
                        c.C_LAST_NAME,
                        c.C_BIRTH_DAY,
                        c.C_BIRTH_MONTH,
                        c.C_BIRTH_YEAR,
                        c.C_EMAIL_ADDRESS,
                        a.CA_STREET_NUMBER,
                        a.CA_STREET_NAME,
                        a.CA_CITY,
                        a.CA_STATE,
                        a.CA_COUNTRY
                    FROM SNOWFLAKE_SAMPLE_DATA.TPCDS_SF100TCL.CUSTOMER c
                    INNER JOIN SNOWFLAKE_SAMPLE_DATA.TPCDS_SF100TCL.CUSTOMER_ADDRESS a
                        ON c.C_CURRENT_ADDR_SK = a.CA_ADDRESS_SK
                        WHERE c.C_CUSTOMER_SK = ?
                    """;
            log.debug("mapping customer with id {}",id);

            CustomerDto customer = jdbcTemplate.queryForObject(
                    customerByIdQuery,
                    new Object[]{id},
                    (customers, rowNum) -> new CustomerDto(
                            customers.getLong("C_CUSTOMER_SK"),
                            customers.getString("C_FIRST_NAME"),
                            customers.getString("C_LAST_NAME"),
                            customers.getInt("C_BIRTH_DAY"),
                            customers.getInt("C_BIRTH_MONTH"),
                            customers.getInt("C_BIRTH_YEAR"),
                            customers.getString("C_EMAIL_ADDRESS"),
                            new AddressDto(
                                    customers.getString("CA_STREET_NUMBER"),
                                    customers.getString("CA_STREET_NAME"),
                                    customers.getString("CA_CITY"),
                                    customers.getString("CA_STATE"),
                                    customers.getString("CA_COUNTRY")
                            )
                    )
            );
            log.info("Starting process customerProducer whith customer {}",customer);
            customerProducer.sendCustomer(customer);
            log.info("Finished process customerProducer");
            return customer;
        }catch(EmptyResultDataAccessException e){
            log.warn("Customer {} not found",id);
            throw new CustomerException(id);
        }
    }

    }



