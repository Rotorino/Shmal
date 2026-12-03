package ru.rotorino.shmal.hw26;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class BankAccountTest {
    @Test void protectsBalance() {
        BankAccount account = new BankAccount("Иван", -1);
        assertEquals(0, account.getBalance());
        account.deposit(-1); account.deposit(0); assertEquals(0, account.getBalance());
        account.deposit(100); account.withdraw(101); account.withdraw(0); account.withdraw(-1);
        assertEquals(100, account.getBalance());
        account.withdraw(40); assertEquals(60, account.getBalance()); assertEquals("Иван", account.getOwnerName());
    }
}
