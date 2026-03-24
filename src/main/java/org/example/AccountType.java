package org.example;

public class AccountType {

    private String name;

    public AccountType() {
    }

    public AccountType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String mostrarTipo() {
        return name;
    }
}
