package org.example;

import java.time.LocalDate;

public class Transaction {

    private int transactionId;
    private String type;
    private double amount;
    private LocalDate date;
    private String description;


    public Transaction(int transactionId, String type, double amount, LocalDate date, String description) {
        this.transactionId = transactionId;
        this.type = type;
        this.amount = amount;
        this.date = date;
        this.description = description;
    }

    // Getters and Setters
    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String mostrarTransaccion() {
        return "ID: " + transactionId +
                " | Tipo: " + type +
                " | Monto: " + amount +
                " | Fecha: " + date +
                " | Descripción: " + description;
    }
}

