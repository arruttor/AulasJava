/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package entitties;

/**
 *
 * @author Vtorg
 */
public class Employ {

    public String Name;
    public double grossSalary;
    public double tax;

    public double NetSalary(){
        return grossSalary - tax;
    }

    public void IncreaseSalary(double percentage){
        this.grossSalary = (this.grossSalary * (percentage/100)) + this.grossSalary;
    }


    public String toString(){
        return "Employ: " + Name+ ", $ " + NetSalary();
    }
}
