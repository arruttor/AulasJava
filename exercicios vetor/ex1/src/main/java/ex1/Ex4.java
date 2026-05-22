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
public class Ex4 {
        public static void main(String[] args) {
            Locale.setDefault(Locale.US);
            Scanner sc = new Scanner(System.in);

            System.out.print("Quantas numeros você vai digitar?");
            int qt = sc.nextInt();
            int[] idade = new int[qt];     
            double baixa = 0;

            for(int i = 0; i<qt; i++){
            System.out.print("Digite um numero: ");
            idade[i] = sc.nextInt();
            }
            for(int num:idade){
                if(num % 2 == 0){
                    System.out.printf("%d ",num);
                    baixa++;
                }
            }

            System.out.printf("\nQuantidade de numeros pares = %d", baixa);

        }
}
