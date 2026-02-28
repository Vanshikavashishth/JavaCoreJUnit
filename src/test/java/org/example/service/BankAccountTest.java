package org.example.service;

import org.example.model.BankAccount;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {

    @Test
    void testDepositWithdraw() {

        BankAccount account = new BankAccount(1000);

        account.deposit(500);
        account.withdraw(200);

        assertEquals(1300, account.getBalance());
    }

    @Test
    void testInsufficientBalance() {

        BankAccount account = new BankAccount(100);

        assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(500));
    }
}