package org.example.service;

import org.example.entity.BankAccount;

public interface BankAccountService {
    public double checkBalance(BankAccount bankAccount);
    public double deposit(BankAccount bankAccount ,double amount);
    public double withDraw(BankAccount bankAccount,double amount);
}
