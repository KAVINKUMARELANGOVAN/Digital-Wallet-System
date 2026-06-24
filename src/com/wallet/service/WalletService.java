package com.wallet.service;

import java.util.Scanner;

import com.wallet.dao.WalletDAO;
import com.wallet.dao.WalletDAOImpl;

public class WalletService {

    public void start() {

        Scanner sc = new Scanner(System.in);

        WalletDAO dao = new WalletDAOImpl();

        while(true) {

            System.out.println("\n===== DIGITAL WALLET SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Recharge Wallet");
            System.out.println("3. Transfer Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            System.out.println("Enter Choice:");
            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

            case 1:
                dao.createAccount();
                break;

            case 2:
                dao.rechargeWallet();
                break;

            case 3:
                dao.transferMoney();
                break;

            case 4:
                dao.checkBalance();
                break;

            case 5:
                dao.transactionHistory();
                break;

            case 6:
                System.out.println("Thank You");
                System.exit(0);

            default:
                System.out.println("Invalid Choice");
            }
        }
    }
}