package com;

public class TransferCompletedEvent {
    private final Transaction transaction;

    public TransferCompletedEvent(Transaction transaction) {

        this.transaction = transaction;

    }

    public Transaction getTransaction() {

        return transaction;

    }

}
