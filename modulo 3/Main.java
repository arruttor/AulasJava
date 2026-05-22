
import java.util.Locale;

class Main{
    public static void main(String[] args) {
        String product1 = "computer";
        String product2 = "Office desk";


        int age = 30;
        int code = 5290;
        char gender ='F';

        double price1 = 2100.0;
        double price2 = 650.50;
        double measure = 53.234567;


        System.out.printf("Products: \n %s, wich price is $ %.2f\n %s, wich price is $ %.2f\n\n", product1,price1, product2, price2);
        System.out.printf("Record: %d years oldm comde %d and gender: %c\n\n",age, code, gender);
        System.out.printf("Measue with eight decimal places: %.8f\nRounded (three decimal places): %.3f\n",measure,measure);
        Locale.setDefault(Locale.US);
        System.out.printf("Usdecimal point: %.3f\n",measure);


    

    }
}