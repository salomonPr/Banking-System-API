package com.api.banking_system.controller;

import com.api.banking_system.container.Account;
import com.api.banking_system.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/account")
public class AccountController {

    @Autowired
    private AccountService service;

    @GetMapping("/getall")
    public Account getAccountDetailsByAccountNo(@RequestParam("account_no") Long account_no) {
        return service.getAccountDetailsByAccountNo(account_no);
    }

    @PostMapping("/create")
    public ResponseEntity<Account> createAccount(@RequestBody Account account) {
        Account createAccount = service.createAccount(account);

        return ResponseEntity.status(HttpStatus.CREATED).body(createAccount);
    }

    @GetMapping("/checkyouraccount/{account_id}")
    public Account getAccount(@PathVariable Long account_id) {
        Account account= service.getAccountDetailsByAccountNo(account_id);
        return account;
    }

    @GetMapping("/getallaccounts")
    public List<Account> getAllAccounts() {
        List<Account> allAccountDatails = service.getAllAccountsDetails();
        return allAccountDatails;
    }

    @PutMapping("/deposit/{account_id}/{amount}")
    public Account depositeAccont(@PathVariable Long account_id, @PathVariable double amount) {
        Account account = service.Deposit(account_id,amount);
        return account;
    }

    @PutMapping("/widraw/{account_id}/{amount}")
    public Account widrawAccont(@PathVariable Long account_id, @PathVariable double amount) {
        Account account = service.Withdrawal(account_id,amount);
        return account;
    }

    @DeleteMapping("/delete/{account_id}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long account_id) {
        service.closeAccount(account_id);
        return ResponseEntity.ok("Account has been deleted");
    }

}
