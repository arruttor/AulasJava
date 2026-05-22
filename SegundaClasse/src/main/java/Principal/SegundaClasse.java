/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Principal;
import java.util.Locale;
import java.util.Scanner;

import entitties.Produto;
/**
 *
 * @author Vtorg
 */
public class SegundaClasse {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        int quantidade;
        Scanner sc = new Scanner(System.in);
        
        int alternativa = 1;
        String Name = sc.nextLine();
        double Price = sc.nextDouble();
        int Quantity = sc.nextInt();

        Produto p1 = new Produto(Name, Price, Quantity);
        while (alternativa != 0) { 
            switch (alternativa) {
                case 1 :
                    System.out.println(p1.toString());
                    break;

                case 2 :
                    System.out.println("Quantos produtos deseja adicionar?");
                    quantidade = sc.nextInt();
                    p1.AddProducts(quantidade);
                    System.out.println("Foram adicionados " + quantidade + " produtos ao estoque");
                    break;
                case 3:
                    System.out.println("Quantos produtos deseja remover?");
                    quantidade = sc.nextInt();
                    p1.RemoveProducts(quantidade);
                    System.out.println("Foram removidos " + quantidade + " produtos ao estoque");
                    break;
                default:
                    throw new AssertionError();
            }     
            System.out.println("oque deseja fazer agora: 1 - ver dados 2 - adicionar quantidade 3 - remover quantidade 0 - Sair");
            alternativa = sc.nextInt();   
        }
        sc.close();
    }

}

