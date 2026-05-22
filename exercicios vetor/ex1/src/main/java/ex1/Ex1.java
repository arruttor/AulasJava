/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ex1;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author Vtorg
 */
public class Ex1 {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int i;

        System.out.print("Quantos numeros você vai digitar");
        i = sc.nextInt();
        
        int[] vec = new int[i];

        for (int n = 0; n < vec.length; n++) {
            System.out.print("Digite um numero: ");
            vec[n] = sc.nextInt();
        }
        System.out.println("NUMEROS NEGATIVOS:");

        for(int n:vec){
            if(n<0)
                System.out.println(n);
        }
        asd


    }
}
