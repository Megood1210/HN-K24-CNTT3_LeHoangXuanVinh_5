package com;

public class Napas247FeeStrategy
        implements FeeStrategy {

    @Override
    public double calculateFee(double amount) {

        return amount < 2_000_000
                ? 2000
                : 5000;

    }

}
