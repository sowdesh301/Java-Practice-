package com.java;
import java.util.*;
abstract class Bank {
    String name;

    Bank(String name) {
        this.name = name;
    }

    public void Bankdetails() {
        
    }
}

class SBI extends Bank {
    int balance;
    int withdraw;
    int deposit;

    SBI(String name, int balance, int withdraw, int deposit) {
        super(name);
        this.balance = balance;
        this.withdraw = withdraw;
        this.deposit = deposit;
    }

   
    public void Bankdetails() {
        System.out.println("Bank details:");
        System.out.println("Name: " + this.name);
        System.out.println("Balance: " + this.balance);
        System.out.println("Withdraw: " + this.withdraw);
        System.out.println("Deposit: " + this.deposit);
    }
}

public class abs {
    public static void main(String[] args) {
        /*Scanner sc = new Scanner(System.in);

        System.out.print("Enter bank name: ");
        String bankname = sc.nextLine();
        System.out.println("____");
        System.out.println("  |");
        System.out.println("  |");
        System.out.println("____ndian Bank");

        System.out.print("Enter balance: ");
        int balance = sc.nextInt();

        System.out.print("Enter withdrawal amount: ");
        int withdraw = sc.nextInt();

        System.out.print("Enter deposit amount: ");
        int deposit = sc.nextInt();
*/
        SBI sbi = new SBI("sowdesh",10000 , 100, 1000);
        sbi.Bankdetails();
    }
}
