package com.bank.digital.kyc.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/kyc")
public class KycController {

    @GetMapping("/status/{accountNo}")
    public String getKycStatus(@PathVariable Long accountNo){
        return "Status";
    }

    @PutMapping("/trigger/{accountNo}")
    public String triggerManually(@PathVariable Long accountNo){
        return "Triggered";
    }
}
