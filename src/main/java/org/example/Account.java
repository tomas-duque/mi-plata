package org.example;

public class Account {

    private String accountNumber;
    private double balance;
    private String status;
    private String creationDate;
    private AccountType accountType;
    private User user;


    public Account(String accountNumber, double balance, String status, String creationDate, AccountType accountType, User user) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.status = status;
        this.creationDate = creationDate;
        this.accountType = accountType;
        this.user = user;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(String creationDate) {
        this.creationDate = creationDate;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }


    public void depositar(double monto) {
        if (monto > 0 && status.equalsIgnoreCase("ACTIVE")) {
            balance += monto;
            System.out.println("Depósito exitoso.");
        } else {
            System.out.println("Depósito inválido.");
        }
    }


    public void retirar(double monto) {
        if (!status.equalsIgnoreCase("ACTIVE")) {
            System.out.println("La cuenta no está activa.");
            return;
        }

        if (monto > 0 && balance >= monto) {
            balance -= monto;
            System.out.println("Retiro exitoso.");
        } else {
            System.out.println("Fondos insuficientes.");
        }
    }


    public void mostrarSaldo() {
        System.out.println("Saldo actual: " + balance);
    }


    public void mostrarCuenta() {
        System.out.println("Cuenta: " + accountNumber +
                " | Saldo: " + balance +
                " | Estado: " + status +
                " | Tipo: " + accountType.mostrarTipo() +
                " | Usuario: " + user.mostrarUsuario());
    }
}
