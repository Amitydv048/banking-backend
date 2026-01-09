package com.banking.controller;

import com.banking.dto.TransferRequest;
import com.banking.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/banking")
public class AccountController {

    private final AccountService accountService;

    @Autowired
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transferFunds(@RequestBody @Valid TransferRequest request) {
        accountService.transferFunds(
                request.getSourceAccountNumber(),
                request.getTargetAccountNumber(),
                request.getAmount());
        return ResponseEntity.ok("Transfer successful");
    }
}
