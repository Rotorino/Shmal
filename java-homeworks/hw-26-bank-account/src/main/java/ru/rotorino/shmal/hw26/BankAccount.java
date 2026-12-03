package ru.rotorino.shmal.hw26;
public class BankAccount {
    private final String ownerName;
    private double balance;
    public BankAccount(String ownerName, double balance) { this.ownerName = ownerName; this.balance = Math.max(0, balance); }
    public void deposit(double amount) { if (amount > 0) { balance += amount; System.out.println("Счёт пополнен: " + amount); } }
    public void withdraw(double amount) { if (amount > 0) { if (amount <= balance) balance -= amount; else System.out.println("Недостаточно средств"); } }
    public double getBalance() { return balance; }
    public String getOwnerName() { return ownerName; }
}
