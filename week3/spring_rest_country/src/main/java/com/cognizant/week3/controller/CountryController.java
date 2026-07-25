package com.cognizant.week3.controller;

import com.cognizant.week3.exception.CountryNotFoundException;
import com.cognizant.week3.model.Country;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/countries")
public class CountryController {

    private final List<Country> countries = new ArrayList<>();

    public CountryController() {
        countries.add(new Country("IN", "India"));
        countries.add(new Country("US", "United States"));
        countries.add(new Country("DE", "Germany"));
        countries.add(new Country("JP", "Japan"));
    }

    @GetMapping
    public List<Country> getAllCountries() {
        return countries;
    }

    @GetMapping("/{code}")
    public Country getCountryByCode(@PathVariable String code) {
        return countries.stream()
                .filter(c -> c.getCode().equalsIgnoreCase(code))
                .findFirst()
                .orElseThrow(() -> new CountryNotFoundException(code));
    }

    @PostMapping
    public ResponseEntity<Country> addCountry(@Valid @RequestBody Country country) {
        countries.add(country);
        return new ResponseEntity<>(country, HttpStatus.CREATED);
    }

    @PutMapping("/{code}")
    public Country updateCountry(@PathVariable String code, @Valid @RequestBody Country updatedCountry) {
        Country existing = getCountryByCode(code);
        existing.setName(updatedCountry.getName());
        return existing;
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<Void> deleteCountry(@PathVariable String code) {
        Country existing = getCountryByCode(code);
        countries.remove(existing);
        return ResponseEntity.noContent().build();
    }
}
