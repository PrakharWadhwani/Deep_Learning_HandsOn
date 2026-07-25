package com.cognizant.week4.controller;

import com.cognizant.week4.model.Loan;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/loans")
public class LoanController {

    @GetMapping("/{id}")
    public Loan getLoanDetails(@PathVariable String id) {
        return new Loan(id, "Home Loan", 450000.0);
    }
}
