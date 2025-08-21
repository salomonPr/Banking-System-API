package com.api.banking_system.service;

import com.api.banking_system.container.Account;

import java.util.List;

public interface AccountService {

     Account createAccount(Account account);
     Account getAccountDetailsByAccountNo(Long account_id);
     List<Account> getAllAccountsDetails();
     Account Deposit(Long accountNo, double amount);
     Account Withdrawal(Long account, double amount);
     void closeAccount(Long accountNo);


}
