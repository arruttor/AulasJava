
import java.util.Locale;
import java.util.Scanner;

class Main{
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        
        Scanner scan = new Scanner(System.in);

        String s = scan.next();
        System.out.println("Você digitou: "+ s);
        int i = scan.nextInt();
        System.out.println("Você digitou: "+ i);
        double d = scan.nextDouble();
        System.out.println("Você digitou: "+ d);        
        char c = scan.next().charAt(0);
        System.out.println("Você digitou: "+ c);

        String x;
        int y;
        double z;

        x = scan.next();
        y = scan.nextInt();
        z = scan.nextDouble();

        System.out.println("Digitados\n");
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
        
        scan.close();


        switch (y) {
            case 1:
                 System.out.println(".()");   
                break;

            case 2:
            default:
                throw new AssertionError();
        }
    }
}