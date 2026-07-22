package com.bank.digital.transactions.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transaction")
public class TransactionController {

    @PutMapping("/withdraw/{accountNo}")
    public String withdraw(@PathVariable Long accountNo){
        return "withdraw";
    }

    @PutMapping("/deposit/{accountNo}")
    public String deposit(@PathVariable Long accountNo){
        return "deposit";
    }

    @PutMapping("/transfer/{fromAcc}/{toAcc}")
    public String transfer(@PathVariable Long accountNo){
        return "transfer";
    }
}
