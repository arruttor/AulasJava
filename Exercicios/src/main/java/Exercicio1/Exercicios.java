/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Exercicio1;

import java.util.Locale;
import java.util.Scanner;

import entitties.Rectangle;


/**
 *
 * @author Vtorg
 */
public class Exercicios {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Rectangle rc = new Rectangle();

        rc.width = sc.nextDouble();
        rc.heigth = sc.nextDouble();

        System.out.println(rc.toString());


        sc.close();
    }
}
