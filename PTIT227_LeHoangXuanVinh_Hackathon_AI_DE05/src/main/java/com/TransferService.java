package com;

import com.EventPublisher;
import com.FeeStrategy;
import com.FeeStrategyFactory;

public class TransferService {
    private final FeeStrategyFactory feeFactory;
    private final EventPublisher eventPublisher;

    public TransferService(FeeStrategyFactory feeFactory, EventPublisher eventPublisher) {
        this.feeFactory = feeFactory;
        this.eventPublisher = eventPublisher;
    }

    public Transaction processTransfer(Account fromAcc, Account toAcc, double amount, String transferType) {

        if (fromAcc.getBalance() < amount) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        FeeStrategy strategy = feeFactory.get(transferType);

        if (strategy == null) {
            throw new IllegalArgumentException("Unsupported transfer type");
        }

        double fee = strategy.calculateFee(amount);

        fromAcc.deduct(amount + fee);
        toAcc.add(amount);

        Transaction transaction = new Transaction(fromAcc, toAcc, amount, fee, "SUCCESS");

        eventPublisher.publish(new TransferCompletedEvent(transaction));

        return transaction;
    }
}