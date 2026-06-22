package com.vacation.vacationCheckout.config;

import com.vacation.vacationCheckout.dao.*;
import com.vacation.vacationCheckout.entities.*;
import jakarta.transaction.UserTransaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private final CustomerRepository customerRepository;

    @Autowired
    private final CartItemRepository cartItemRepository;

    @Autowired
    private final ExcursionRepository excursionRepository;

    @Autowired
    private final DivisionRepository divisionRepository;

    public DataInitializer(CustomerRepository customerRepository, CartItemRepository cartItemRepository, ExcursionRepository excursionRepository, DivisionRepository divisionRepository) {
        this.customerRepository = customerRepository;
        this.cartItemRepository = cartItemRepository;
        this.excursionRepository = excursionRepository;
        this.divisionRepository = divisionRepository;
    }


    @Override
    public void run(String... args) throws Exception {


        Set<Customer> customersToAdd = new HashSet<>(customerRepository.findAll());
        List<String> firstNames = List.of("Jane", "Alice", "Bob", "Eve", "Kris", "Joe");

        while (customersToAdd.size() < 6) {
            String firstName = firstNames.get(customersToAdd.size());
            Customer customer = new Customer();
            customer.setFirstName(firstName);
            customer.setLastName("Doe");
            customer.setAddress("123 Street Road");
            customer.setPostal_code("12345");
            customer.setPhone("1234567890");
            customer.setDivision(5L);
            customersToAdd.add(customer);
            customerRepository.save(customer);
        }
    }

}