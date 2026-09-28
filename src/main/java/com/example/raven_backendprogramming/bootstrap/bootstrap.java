package com.example.raven_backendprogramming.bootstrap;

import com.example.raven_backendprogramming.dao.CustomerRepository;
import com.example.raven_backendprogramming.dao.DivisionRepository;
import com.example.raven_backendprogramming.entities.Customer;
import com.example.raven_backendprogramming.entities.Division;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

public class bootstrap {

    /**
     * Adds sample customers when the application starts.
     *
     * Existing customers are preserved. Each sample customer's phone number
     * is checked before saving so restarting the application does not create
     * duplicate sample records.
     */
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
            // Every sample customer must belong to an existing division.
            Division division = divisionRepository.findById(1L).orElse(null);

            if (division == null) {
                System.out.println("Division not found. Customers were not added.");
                return;
            }

            // Collect existing phone numbers to check each sample individually.
            Set<String> existingPhones = new HashSet<>();
            for (Customer existingCustomer : customerRepository.findAll()) {
                existingPhones.add(existingCustomer.getPhone());
            }

            int added = 0;
            added += addIfMissing(existingPhones, division, "John", "Smith",
                    "123 Main Street", "60601", "3125551111");
            added += addIfMissing(existingPhones, division, "Jane", "Doe",
                    "456 Oak Avenue", "60540", "6305552222");
            added += addIfMissing(existingPhones, division, "Michael", "Johnson",
                    "789 Pine Road", "61101", "8155553333");
            added += addIfMissing(existingPhones, division, "Sarah", "Brown",
                    "101 Maple Drive", "60431", "8155554444");
            added += addIfMissing(existingPhones, division, "David", "Wilson",
                    "202 Cedar Lane", "60007", "8475555555");

            System.out.println(added + " sample customers added.");
        }

        /**
         * Saves a sample customer only if its phone number is not already present.
         *
         * @return 1 if the customer was saved, or 0 if it already existed
         */
        private int addIfMissing(Set<String> existingPhones, Division division,
                                 String firstName, String lastName,
                                 String address, String postalCode, String phone) {
            if (existingPhones.contains(phone)) {
                return 0;
            }

            Customer customer = new Customer();
            customer.setFirstName(firstName);
            customer.setLastName(lastName);
            customer.setAddress(address);
            customer.setPostal_code(postalCode);
            customer.setPhone(phone);
            customer.setDivision(division);

            customerRepository.save(customer);
            existingPhones.add(phone);
            return 1;
        }
    }
}