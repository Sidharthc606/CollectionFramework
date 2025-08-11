package org.example.entity;

public class BankAccount {

    private int custId;
    private String custName;
    private Long custAccountNumber;
    private double amount;
    private final static int limit = 100000;

    public static int getLimit(){
        return limit;
    }

    public int getCustId() {
        return custId;
    }

    public void setCustId(int custId) {
        this.custId = custId;
    }

    public String getCustName() {
        return custName;
    }

    public void setCustName(String custName) {
        this.custName = custName;
    }

    public Long getCustAccountNumber() {
        return custAccountNumber;
    }

    public void setCustAccountNumber(Long custAccountNumber) {
        this.custAccountNumber = custAccountNumber;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public BankAccount(){

    }

    public BankAccount(int custId, String custName, Long custAccountNumber, double amount) {
        this.custId = custId;
        this.custName = custName;
        this.custAccountNumber = custAccountNumber;
        this.amount = amount;
    }
}
