package com.example.raven_backendprogramming;

import com.example.raven_backendprogramming.entities.Country;
import com.example.raven_backendprogramming.entities.Customer;
import com.example.raven_backendprogramming.entities.Division;
import com.example.raven_backendprogramming.entities.Vacation;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;

@SpringBootApplication
public class RavenBackendprogrammingApplication {

    public static void main(String[] args) {
        SpringApplication.run(RavenBackendprogrammingApplication.class, args);
    }
    @Bean
    public RepositoryRestConfigurer repositoryRestConfigurer() {
        return RepositoryRestConfigurer.withConfig(config -> {
            config.exposeIdsFor(
                    Customer.class,
                    Country.class,
                    Division.class,
                    Vacation.class
            );
        });
    }

}
