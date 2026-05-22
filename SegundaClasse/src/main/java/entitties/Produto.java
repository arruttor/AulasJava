/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package entitties;

/**
 *
 * @author Vtorg
 */
public class Produto {
    private String Name;
    private double Price;
    private int Quantity;

    public Produto(){

    }
    public Produto(String name, double price, int quantity){
        this.Name = name;
        this.Price = price;
        this.Quantity = quantity;
    }

    public Produto(String name, double price){
        this.Name = name;
        this.Price = price;
    }


    public double TotalvalueStock(){
        return Quantity * Price;
    }

    public void AddProducts(int quantity){
        this.Quantity+=quantity;
    }

    public void RemoveProducts(int quantity){
        this.Quantity-=quantity;
    }

    public String toString(){
       return ("##### DADOS DO PRODUTO #####\n" +
        "Nome: " + this.Name+"\n"+
        "Preço: $" + this.Price+"\n"+
        "Quantidade: " + this.Quantity+"\n"+
        "Total: $" + this.TotalvalueStock()+"\n"+
        "############################\n\n\n\n");
    }
    

}
