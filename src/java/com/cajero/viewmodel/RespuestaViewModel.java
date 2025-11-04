package com.cajero.viewmodel;

public class RespuestaViewModel {
    
    private boolean success;
    private String message;
    private double newBalance; // Opcional

    // ... (Constructores, Getters y Setters) ...
    public RespuestaViewModel(boolean success, String message) {
        this.success = success;
        this.message = message;
    }
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public double getNewBalance() { return newBalance; }
    public void setNewBalance(double newBalance) { this.newBalance = newBalance; }
}