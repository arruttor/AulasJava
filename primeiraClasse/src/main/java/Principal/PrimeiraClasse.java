/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Principal;

import java.util.Locale;
import java.util.Scanner;

import entitties.Triangle;
/**
 *
 * @author Vtorg
 */
public class PrimeiraClasse {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        Triangle x = new Triangle();
        Triangle y = new Triangle();
        double p;

        x.a = sc.nextDouble();
        x.b = sc.nextDouble();
        x.c = sc.nextDouble();
        y.a = sc.nextDouble();
        y.b = sc.nextDouble();
        y.c = sc.nextDouble();

        

        double areax = x.area();
        
        double areay = y.area();

        System.out.printf("Triangle X area %4f\n", areax);
        System.out.printf("Triangle Y area %4f\n", areay);



        if(areax >  areay){
            System.out.printf("Larger area: X");
        }
        else{
            System.out.printf("Larger area: Y");
        }



    }

    
}
