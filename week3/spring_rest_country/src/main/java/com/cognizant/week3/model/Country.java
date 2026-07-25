package com.cognizant.week3.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Country {

    @NotNull(message = "Country code cannot be null")
    @Size(min = 2, max = 3, message = "Country code must be 2 or 3 characters")
    private String code;

    @NotNull(message = "Country name cannot be null")
    @Size(min = 2, max = 50, message = "Country name must be between 2 and 50 characters")
    private String name;

    public Country() {}

    public Country(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
