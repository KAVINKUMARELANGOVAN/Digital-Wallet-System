package com.wallet.dao;

public interface WalletDAO {

    void createAccount();

    void rechargeWallet();

    void transferMoney();

    void checkBalance();

    void transactionHistory();
}