package com.bank;
public class Customer {

    private String customerId;
    private String name;
    private Account account;

   
   

    // 🔹 Getter and Setter for customerId
    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    // 🔹 Getter and Setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // 🔹 Getter and Setter for account
    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    // Print method
    @Override
    public String toString() {
        return "Customer [customerId=" + customerId +
               ", name=" + name +
               ", account=" + account + "]";
    }
}
