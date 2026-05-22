/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entitties;

/**
 *
 * @author Vtorg
 */
public class Account {

    private int id;
    private String client;
    private double saldo;
    public static final double WITHDRAW_TAX = 5;

    public Account(int id, String client, double inittialDeposit) {
        this.id = id;
        this.client = client;
        Deposit(inittialDeposit);
    }

    public Account(int id, String client) {
        this.id = id;
        this.client = client;
    }

    public int GetId() {
        return this.id;
    }

    public String GetClient() {
        return this.client;
    }

    public void SetClient(String client) {
        this.client = client;
    }

    public double GetSaldo() {
        return this.saldo;
    }

    public void Deposit(double cash) {
        if (cash > 0) {
            this.saldo += cash;
        }

    }

    public void Withdraw(double cash) {

        this.saldo = this.saldo - (cash + 5);

    }

    public String toString(){

        return String.format("Account %d, Holder: %s, Balance: $ %.2f\n",GetId(),GetClient(),GetSaldo());
    }

}
