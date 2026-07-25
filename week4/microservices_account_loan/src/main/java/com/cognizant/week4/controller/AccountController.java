package com.cognizant.week4.controller;

import com.cognizant.week4.model.Account;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @GetMapping("/{id}")
    public Account getAccountDetails(@PathVariable String id) {
        return new Account(id, "Savings", 25450.75);
    }
}
