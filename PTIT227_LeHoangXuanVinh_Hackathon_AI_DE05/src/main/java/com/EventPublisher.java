package com;

public interface EventPublisher {
    void publish(TransferCompletedEvent event);
}