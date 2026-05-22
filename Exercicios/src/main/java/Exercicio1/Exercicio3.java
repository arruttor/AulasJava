/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Exercicio1;
import java.util.Locale;
import java.util.Scanner;

import entitties.Student;
/**
 *
 * @author Vtorg
 */
public class Exercicio3 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Student s1 = new Student();
        
        s1.name = sc.nextLine();
        s1.a1= sc.nextDouble();
        s1.a2= sc.nextDouble();
        s1.a3= sc.nextDouble();

        System.out.println(s1);
    }

}
