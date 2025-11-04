package com.cajero.viewmodel;

public class ExternoRetiroDTO {

    private String cardNumber;
    private double amount;
    private String pin;

    // Constructor para mapeo fácil
    public ExternoRetiroDTO(String cardNumber, double amount, String pin) {
        this.cardNumber = cardNumber;
        this.amount = amount;
        this.pin = pin;
    }
    
    // ... (Getters y Setters) ...
    public String getCardNumber() { return cardNumber; }
    public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getPin() { return pin; }
    public void setPin(String pin) { this.pin = pin; }
}