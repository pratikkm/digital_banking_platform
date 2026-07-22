package com.bank.digital.audit.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/audit")
public class AuditController {

    @GetMapping("/report/{accountNo}")
    public String getAuditReport(@PathVariable Long accountNo){
        return "Report";
    }

    @GetMapping("/scan/{accountNo}")
    public String getAuditReport(){
        return "Scanner";
    }
}
