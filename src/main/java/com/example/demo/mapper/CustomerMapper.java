package com.example.demo.mapper;

import com.example.demo.dto.CustomerRequest;
import com.example.demo.dto.CustomerResponse;
import com.example.demo.entity.Customer;

public class CustomerMapper {

    public static CustomerResponse toResponse(Customer entity) {
        return new CustomerResponse(
                entity.getCustomerId(),
                entity.getCustomerName(),
                entity.getContactName(),
                entity.getAddress(),
                entity.getCity(),
                entity.getPostalCode(),
                entity.getCountry()
        );
    }

    public static Customer toEntity(CustomerRequest dto) {
        Customer customer = new Customer();
        customer.setCustomerName(dto.getCustomerName());
        customer.setContactName(dto.getContactName());
        customer.setAddress(dto.getAddress());
        customer.setCity(dto.getCity());
        customer.setPostalCode(dto.getPostalCode());
        customer.setCountry(dto.getCountry());

        return customer;
    }
}
