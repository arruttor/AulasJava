/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package entitties;

/**
 *
 * @author Vtorg
 */
public class Student {
    public String name;
    public double a1,a2,a3;



    public double TotalPoint(){
        return a1+a2+a3;
    }

    public boolean YearPass(){
        return TotalPoint() >=60;
    }

    public double CalcRestPoinst(){
        return 60 - TotalPoint();
    }

    public String toString(){
        if(YearPass()){
            return "FINAL GRADE = " + TotalPoint() + "\nPASS";
        }
        else{
            return "FINAL GRADE = " + TotalPoint() + "\nFAILED\nMISSING " + CalcRestPoinst() + " Points";
        }
    }
}
