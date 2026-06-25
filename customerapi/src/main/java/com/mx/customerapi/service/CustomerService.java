package com.mx.customerapi.service;

import com.mx.customerapi.dto.AddressDto;
import com.mx.customerapi.dto.CustomerDto;
import com.mx.customerapi.exception.customer.CustomerException;
import com.mx.customerapi.mapper.CustomerMapper;
import com.mx.customerapi.model.Address;
import com.mx.customerapi.model.Customer;
import com.mx.customerapi.producer.CustomerProducer;
import com.mx.customerapi.response.CustomerResponse;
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
    private final CustomerMapper customerMapper;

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

    public List<CustomerResponse> getCustomers(int page, int size) {
        log.info("Starting process getCustomers with parameters page{}, size{}", page, size);
        if (page < 0||size < 0) {
            log.warn("Invalid page number {} or size {}", page, size);
            throw new IllegalArgumentException("page and size must be greater than or equal to 0");
        }
        int offset=page*size;
        log.debug("offset:{}",offset);
        String listCustomersQuery = """
                SELECT
                            c.C_CUSTOMER_SK,
                            c.C_CUSTOMER_ID,
                            c.C_SALUTATION,
                            c.C_FIRST_NAME,
                            c.C_LAST_NAME,
                            c.C_PREFERRED_CUST_FLAG,
                            c.C_BIRTH_DAY,
                            c.C_BIRTH_MONTH,
                            c.C_BIRTH_YEAR,
                            c.C_BIRTH_COUNTRY,
                            c.C_LOGIN,
                            c.C_EMAIL_ADDRESS,
                            c.C_LAST_REVIEW_DATE,
                            c.C_CURRENT_CDEMO_SK,
                            c.C_CURRENT_HDEMO_SK,
                            c.C_CURRENT_ADDR_SK,
                            c.C_FIRST_SHIPTO_DATE_SK,
                            c.C_FIRST_SALES_DATE_SK,
                            a.CA_ADDRESS_SK,
                            a.CA_ADDRESS_ID,
                            a.CA_STREET_NUMBER,
                            a.CA_STREET_NAME,
                            a.CA_STREET_TYPE,
                            a.CA_SUITE_NUMBER,
                            a.CA_CITY,
                            a.CA_COUNTY,
                            a.CA_STATE,
                            a.CA_ZIP,
                            a.CA_COUNTRY,
                            a.CA_GMT_OFFSET,
                            a.CA_LOCATION_TYPE
                
                        FROM SNOWFLAKE_SAMPLE_DATA.TPCDS_SF100TCL.CUSTOMER c
                        INNER JOIN SNOWFLAKE_SAMPLE_DATA.TPCDS_SF100TCL.CUSTOMER_ADDRESS a
                            ON c.C_CURRENT_ADDR_SK = a.CA_ADDRESS_SK
                        LIMIT ?
                        OFFSET ?;
            """;

        log.debug("mapping list of customers");

        List<Customer> listCustomer = jdbcTemplate.query(
                listCustomersQuery,
                pagination -> {
                    pagination.setInt(1, size);
                    pagination.setInt(2, offset);
                },
                (rs, rowNum) -> new Customer(
                        rs.getLong("C_CUSTOMER_SK"),
                        rs.getString("C_CUSTOMER_ID"),
                        rs.getString("C_SALUTATION"),
                        rs.getString("C_FIRST_NAME"),
                        rs.getString("C_LAST_NAME"),
                        rs.getString("C_PREFERRED_CUST_FLAG"),
                        rs.getInt("C_BIRTH_DAY"),
                        rs.getInt("C_BIRTH_MONTH"),
                        rs.getInt("C_BIRTH_YEAR"),
                        rs.getString("C_BIRTH_COUNTRY"),
                        rs.getString("C_LOGIN"),
                        rs.getString("C_EMAIL_ADDRESS"),
                        rs.getString("C_LAST_REVIEW_DATE"),
                        rs.getLong("C_CURRENT_CDEMO_SK"),
                        rs.getLong("C_CURRENT_HDEMO_SK"),
                        rs.getLong("C_CURRENT_ADDR_SK"),
                        rs.getLong("C_FIRST_SHIPTO_DATE_SK"),
                        rs.getLong("C_FIRST_SALES_DATE_SK"),
                        new Address(
                                rs.getLong("CA_ADDRESS_SK"),
                                rs.getString("CA_ADDRESS_ID"),
                                rs.getString("CA_STREET_NUMBER"),
                                rs.getString("CA_STREET_NAME"),
                                rs.getString("CA_STREET_TYPE"),
                                rs.getString("CA_SUITE_NUMBER"),
                                rs.getString("CA_CITY"),
                                rs.getString("CA_COUNTY"),
                                rs.getString("CA_STATE"),
                                rs.getString("CA_ZIP"),
                                rs.getString("CA_COUNTRY"),
                                rs.getDouble("CA_GMT_OFFSET"),
                                rs.getString("CA_LOCATION_TYPE")
                        )
                )
        );
        List<CustomerResponse> response=listCustomer
                .stream()
                        .map(customerMapper::toResponse)
                                .toList();

        log.info("Finished process getCustomers");
        return response;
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



