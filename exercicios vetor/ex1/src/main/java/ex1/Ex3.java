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
public class Ex3 {
    
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantas pessoas serao digitadas");
        int qt = sc.nextInt();
        String[] nome = new String[qt];
        int[] idade = new int[qt];
        double[] altura = new double[qt];      
        double media = 0, baixa = 0;

        for(int i = 0; i<qt; i++){
            System.out.printf("Dados da pessoa %d: \n",i+1);
            System.out.print("Nome:");
            sc.nextLine();
            nome[i] = sc.nextLine();
            System.out.print("Idade:");
            idade[i] = sc.nextInt();
            if (idade[i]< 16)
                baixa++;
            System.out.print("Altura:");
            altura[i] = sc.nextDouble();

            media += altura[i];       
            
        }

        media = media/qt;
        baixa = baixa/qt*100;

        System.out.printf("Altura média: %.2f" + media);
        System.out.printf("\nPessoas com menos de 16 anos: %.2f\n ",baixa);
        

        for(int i = 0; i<qt; i++){
            if(idade[i]<16){
                System.out.println(nome[i]);
            }
        }       

    }
}

