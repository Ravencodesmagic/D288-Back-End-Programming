package com.example.raven_backendprogramming.bootstrap;

import com.example.raven_backendprogramming.dao.CustomerRepository;
import com.example.raven_backendprogramming.dao.DivisionRepository;
import com.example.raven_backendprogramming.entities.Customer;
import com.example.raven_backendprogramming.entities.Division;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

public class bootstrap {
    @Component
    public static class BootstrapData implements CommandLineRunner {

        private final CustomerRepository customerRepository;
        private final DivisionRepository divisionRepository;

        public BootstrapData(CustomerRepository customerRepository,
                             DivisionRepository divisionRepository) {
            this.customerRepository = customerRepository;
            this.divisionRepository = divisionRepository;
        }

        @Override
        public void run(String... args) {

            // Prevent duplicate customers every time the application starts
            if (customerRepository.count() > 0) {
                return;
            }

            Division division = divisionRepository.findById(1L).orElse(null);

            if (division == null) {
                System.out.println("Division not found. Customers were not added.");
                return;
            }

            Customer customer1 = new Customer();
            customer1.setFirstName("John");
            customer1.setLastName("Smith");
            customer1.setAddress("123 Main Street");
            customer1.setPostal_code("60601");
            customer1.setPhone("3125551111");
            customer1.setDivision(division);

            Customer customer2 = new Customer();
            customer2.setFirstName("Jane");
            customer2.setLastName("Doe");
            customer2.setAddress("456 Oak Avenue");
            customer2.setPostal_code("60540");
            customer2.setPhone("6305552222");
            customer2.setDivision(division);

            Customer customer3 = new Customer();
            customer3.setFirstName("Michael");
            customer3.setLastName("Johnson");
            customer3.setAddress("789 Pine Road");
            customer3.setPostal_code("61101");
            customer3.setPhone("8155553333");
            customer3.setDivision(division);

            Customer customer4 = new Customer();
            customer4.setFirstName("Sarah");
            customer4.setLastName("Brown");
            customer4.setAddress("101 Maple Drive");
            customer4.setPostal_code("60431");
            customer4.setPhone("8155554444");
            customer4.setDivision(division);

            Customer customer5 = new Customer();
            customer5.setFirstName("David");
            customer5.setLastName("Wilson");
            customer5.setAddress("202 Cedar Lane");
            customer5.setPostal_code("60007");
            customer5.setPhone("8475555555");
            customer5.setDivision(division);

            customerRepository.save(customer1);
            customerRepository.save(customer2);
            customerRepository.save(customer3);
            customerRepository.save(customer4);
            customerRepository.save(customer5);

            System.out.println("Five sample customers added successfully.");
        }
    }
}

