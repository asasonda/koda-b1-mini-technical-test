
// SOAL NOMOR 1 BANK ACCOUNT

package com.technical.model;

import java.math.BigDecimal;

public class BankAccount {
    private long balance;

    public BankAccount(long initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial Balance tidak boleh kurang dari 0 (Positive)");
        }
        this.balance = initialBalance;
    }

    public boolean deposite(long amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount tidak boleh null atau minus");
        }

        balance += amount;
        return  true;
    }

    public boolean withDraw(long amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount tidak boleh null atau minus");
        }

        if (balance < 0) {
            throw new IllegalArgumentException("Saldo ga cukup");
        }
        balance -= amount;
        return true;
    }

    public long getBalance() {
        return balance;
    }
}
