package org.example.service;

import org.example.entity.BankAccount;
import org.example.exception.DepositException;
import org.example.exception.UnsufficientBalanceException;

public class BankAccountServiceImpl implements BankAccountService{

    @Override
    public double checkBalance(BankAccount bankAccount) {
        return bankAccount.getAmount();
    }

    @Override
    public double deposit(BankAccount bankAccount,double amount) {
        if(amount > BankAccount.getLimit()){
            try {
                throw new DepositException("Too much money,can't be processed");
            } catch (DepositException e) {
                System.out.println(e.getMessage());
            }
        }else {
            bankAccount.setAmount(bankAccount.getAmount() + amount);
        }
        return bankAccount.getAmount();
    }

    @Override
    public double withDraw(BankAccount bankAccount,double amount) {
        if(bankAccount.getAmount()<amount){
//            System.out.println("Not sufficient balance");
            try {
                throw new UnsufficientBalanceException("Less money");
            } catch (UnsufficientBalanceException e){
                System.out.println(e.getMessage());
            }
        }else {
            bankAccount.setAmount(bankAccount.getAmount() - amount);
        }
        return bankAccount.getAmount();
    }
}
