package com.wallet.main;

import com.wallet.service.WalletService;

public class Main {

    public static void main(String[] args) {

        WalletService service = new WalletService();

        service.start();
    }
}