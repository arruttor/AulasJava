/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ex1;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author Vtorg
 */
public class Ex2 {
    public static void main(String[] args) {
            Locale.setDefault(Locale.US);
            Scanner sc = new Scanner(System.in);

            int x;

            System.out.print("Quantos numeros voce vai digitar?: ");
            x = sc.nextInt();

            double[] vec = new double[x];

            for (int i = 0; i < vec.length; i++) {
                System.out.println("Digite um numero: ");
                vec[i] = sc.nextDouble();
            }

            double soma = 0, media;
            System.out.print("Valores: ");
            for (double n:vec){
                System.out.printf("%.2f ",n);
                soma+= n;
            }

            media = soma/vec.length;

            System.out.printf("\nSOMA = %.2f\n",soma);
            System.out.printf("\nMEDIA = %.2f\n",media);


    }
}
