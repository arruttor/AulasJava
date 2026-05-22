/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio1;

import java.util.Locale;
import java.util.Scanner;

import utilities.CurrencyConvert;

/**
 *
 * @author Vtorg
 */
public class Exercicio4 {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        double dolarPrice, currentDolar;

        System.out.println("What is the dollar price? ");
        dolarPrice = sc.nextDouble();
        System.out.println("how many dollars will be bought? ");
        currentDolar = sc.nextDouble();

        System.out.println("Amount to be paid in Reais: "+ CurrencyConvert.ConvertedDolars(currentDolar, dolarPrice));

    }

}
