package com;

import java.time.LocalDateTime;
import java.util.UUID;

public class Transaction {

    private final String transactionId;
    private final Account fromAccount;
    private final Account toAccount;
    private final double amount;
    private final double fee;
    private final String status;
    private final LocalDateTime createdAt;

    public Transaction(Account fromAccount, Account toAccount,
                       double amount,
                       double fee,
                       String status) {
        this.transactionId = UUID.randomUUID().toString();
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.fee = fee;
        this.status = status;
        this.createdAt = LocalDateTime.now();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public Account getFromAccount() {
        return fromAccount;
    }

    public Account getToAccount() {
        return toAccount;
    }

    public double getAmount() {
        return amount;
    }

    public double getFee() {
        return fee;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId='" + transactionId + '\'' +
                ", fromAccount=" + fromAccount.getAccountNumber() +
                ", toAccount=" + toAccount.getAccountNumber() +
                ", amount=" + amount +
                ", fee=" + fee +
                ", status='" + status + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
