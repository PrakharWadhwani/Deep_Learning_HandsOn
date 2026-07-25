package com.cognizant.week2;

import com.cognizant.week2.entity.Country;
import com.cognizant.week2.service.CountryService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CountryApplication {

    public static void main(String[] args) {
        System.out.println("Starting Country Management JPA Boot App...");
        SpringApplication.run(CountryApplication.class, args);
    }

    @Bean
    public CommandLineRunner runner(CountryService countryService) {
        return args -> {
            System.out.println("--- Spring Data JPA Country Management Hands-On ---");
            countryService.addCountry(new Country("IN", "India"));
            countryService.addCountry(new Country("US", "United States"));
            countryService.addCountry(new Country("DE", "Germany"));
            countryService.addCountry(new Country("JP", "Japan"));

            System.out.println("Added 4 countries.");
            Country found = countryService.findCountryByCode("IN");
            System.out.println("Find Country by Code 'IN': " + (found != null ? found.getName() : "Not Found"));
            System.out.println("--- Country Management Hands-On Complete ---");
        };
    }
}
