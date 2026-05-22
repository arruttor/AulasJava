/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package entitties;

/**
 *
 * @author Vtorg
 */
public class Rectangle {
    public double width;
    public double heigth;


    public double area(){
        return width*heigth;
    }
    public double Perimeter(){
        return width*2 + heigth*2;
    }

    public double Diagonal(){
        return Math.sqrt(Math.pow(width,2)+ Math.pow(heigth,2));
    }
    public String toString(){
        
        
        return "AREA = "+ this.area() + "\n PERIMETER = " + this.Perimeter() + "\n Diagonal = " + this.Diagonal(); 
    }


}
