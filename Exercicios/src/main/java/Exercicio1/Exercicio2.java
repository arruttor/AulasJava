/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Exercicio1;
import java.util.Locale;
import java.util.Scanner;

import entitties.Employ;



/**
 *
 * @author Vtorg
 */
public class Exercicio2 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Employ e1 = new Employ();
        e1.Name = sc.nextLine();
        e1.grossSalary = sc.nextDouble();
        e1.tax = sc.nextDouble();

        System.out.println(e1);

        System.out.println("quer aumentar o salario em quanto:");

        e1.IncreaseSalary(sc.nextDouble());

        System.out.println(e1);




        sc.close();
    }

}
