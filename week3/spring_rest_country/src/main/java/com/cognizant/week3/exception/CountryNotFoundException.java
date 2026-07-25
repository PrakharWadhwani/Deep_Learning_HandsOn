package com.cognizant.week3.exception;

public class CountryNotFoundException extends RuntimeException {
    public CountryNotFoundException(String code) {
        super("Country with code '" + code + "' not found.");
    }
}
