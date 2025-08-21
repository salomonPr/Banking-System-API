package com.api.banking_system.service;

import com.api.banking_system.container.Account;
import com.api.banking_system.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    AccountRepository Repository;

    @Override
    public Account createAccount(Account account) {
        Account newAccount = Repository.save(account);
        return newAccount;
    }

    @Override
    public Account getAccountDetailsByAccountNo(Long account_id) {
        Optional<Account> account = Repository.findById(account_id);
        if(account.isEmpty()){
            throw new RuntimeException("account not found");
        }

        Account account_found = account.get();
        return account_found;
    }

    @Override
    public List<Account> getAllAccountsDetails() {
        List<Account> listOfAccounts = Repository.findAll();
        return listOfAccounts;
    }

    @Override
    public Account Deposit(Long account_id, double amount) {
        Optional<Account> account = Repository.findById(account_id);
       if(account.isEmpty()){
           throw new RuntimeException("account not found");
       }
       Account account_founded = account.get();
       Double totalBalance = account_founded.getAccount_balance()+amount;
       account_founded.setAccount_balance(totalBalance);
       Repository.save(account_founded);
        return account_founded;
    }

    @Override
    public Account Withdrawal(Long account_id, double amount) {
        Optional<Account> account = Repository.findById(account_id);
        if(account.isEmpty()){
            throw new RuntimeException("account not found");
        }
        Account account_founded = account.get();
        Double account_balance = account_founded.getAccount_balance()-amount;
        account_founded.setAccount_balance(account_balance);
        Repository.save(account_founded);
        return account_founded;
    }

    @Override
    public void closeAccount(Long account_id) {
        getAccountDetailsByAccountNo(account_id);
        Repository.deleteById(account_id);

    }
}
