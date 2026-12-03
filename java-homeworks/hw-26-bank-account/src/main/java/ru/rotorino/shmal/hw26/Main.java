package ru.rotorino.shmal.hw26;
public class Main {
    public static void main(String[] args) {
        BankAccount ivan = new BankAccount("Иван", 1000);
        BankAccount anna = new BankAccount("Анна", 500);
        ivan.deposit(200); anna.withdraw(1000);
        System.out.println(ivan.getOwnerName() + ": " + ivan.getBalance());
        System.out.println(anna.getOwnerName() + ": " + anna.getBalance());
    }
}
