package com.cajero.model;

public class Atm {
    
    private int id;
    private String location;
    private double balance;

    // ... (Constructor vacío, Getters y Setters para todos los campos) ...

    // (Constructor vacío)
    public Atm() {}

    // (Getters y Setters)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
}