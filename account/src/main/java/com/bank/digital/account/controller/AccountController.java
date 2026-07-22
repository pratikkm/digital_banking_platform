package com.bank.digital.account.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/account")
@Tag(name = "Account Management", description = "APIs for account operations like checking balance, creating, and updating accounts")
public class AccountController {

    @Operation(summary = "Get account balance", description = "Retrieves the current available balance for the account.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved balance",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Double.class)))
    })
    @GetMapping("/balance")
    public Double getAccountBalance() {
        return 0d;
    }

    @Operation(summary = "Create a new account", description = "Provisions a new bank account.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Account created successfully",
                    content = @Content(mediaType = "text/plain", schema = @Schema(implementation = String.class)))
    })
    @PostMapping
    public ResponseEntity<String> createAccount() {
        return ResponseEntity.status(HttpStatus.CREATED).body("Created");
    }

    @Operation(summary = "Update an existing account", description = "Updates details for an existing account.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202", description = "Account update request accepted",
                    content = @Content(mediaType = "text/plain", schema = @Schema(implementation = String.class)))
    })
    @PutMapping
    public ResponseEntity<String> updateAccount() {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Updated");
    }
}