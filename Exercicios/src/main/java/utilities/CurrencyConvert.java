/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package utilities;

/**
 *
 * @author Vtorg
 */
public class CurrencyConvert {
    public static final double IOF=6;


    public static double ConvertedDolars(double dolar, double valor){
        return (valor * dolar) * (1+(IOF/100));
    }

}
