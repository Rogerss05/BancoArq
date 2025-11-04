package com.cajero.model;

public class Account {

    private int id;
    private String cardNumber;
    private String pin;
    private double balance;
    private String holderName;

    // ... (Constructor vacío, Getters y Setters para todos los campos) ...
    
    // (Constructor vacío)
    public Account() {}

    // (Getters y Setters)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCardNumber() { return cardNumber; }
    public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber; }
    public String getPin() { return pin; }
    public void setPin(String pin) { this.pin = pin; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public String getHolderName() { return holderName; }
    public void setHolderName(String holderName) { this.holderName = holderName; }
}