package com;

public class CoreBankingSyncListener {

    public void handle(TransferCompletedEvent event) {

        System.out.println("Sync Core Banking");

    }

}
