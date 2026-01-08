package com.bank;


public class Account {

    private String accountNo;
    private String branch;
    private double balance;

    // No-argument constructor (important for Spring XML)
    

    // Getters and Setters
    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // toString method
    @Override
    public String toString() {
        return "Account [accountNo=" + accountNo +
               ", branch=" + branch +
               ", balance=" + balance + "]";
    }
}
