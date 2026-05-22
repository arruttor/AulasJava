/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Principal;

import java.util.Locale;
import java.util.Scanner;

import entitties.Account;

/**
 *
 * @author Vtorg
 */
public class Main {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        int acc_number;
        String client;
        double cash;
        char choice;
        Account a1;

        System.out.println("Enter account number:");
        acc_number = sc.nextInt();
        
        System.out.println("Enter account holder");
        sc.nextLine();
        client = sc.nextLine();
        System.out.println("Is there na initial deposit (y/n)?");
        choice = sc.nextLine().charAt(0);

        if(choice == 'y'){
            System.out.println("Enter initial deposit value:");
            cash = sc.nextDouble();
            a1 = new Account(acc_number, client, cash);
        }
        else{
            a1 = new Account(acc_number, client);
        }

        System.out.printf("Account data:\n");
        System.out.println(a1);

        System.out.println("Enter a deposit value: ");
        cash = sc.nextDouble();

        a1.Deposit(cash);

        System.out.printf("UPDATED Account data:\n");
        System.out.println(a1);
        System.out.println("Enter a withdraw value: ");
        cash = sc.nextDouble();

        a1.Withdraw(cash);
        System.out.printf("UPDATED Account data:\n");
        System.out.println(a1);
        sc.close();

    }
}
