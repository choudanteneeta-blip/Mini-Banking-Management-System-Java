package com.bank.service;

import com.bank.dao.BankDAO;

public class BankService {

    BankDAO dao = new BankDAO();

    // Create Account
    public void create(String name, double balance) {
        dao.createAccount(name, balance);
    }

    // Deposit
    public void deposit(int id, double amount) {
        dao.deposit(id, amount);
    }

    // Withdraw
    public void withdraw(int id, double amount) {
        dao.withdraw(id, amount);
    }

    // Check Balance
    public void checkBalance(int id) {
        dao.checkBalance(id);
    }

    // View All Accounts
    public void viewAllAccounts() {
        dao.viewAllAccounts();
    }
}