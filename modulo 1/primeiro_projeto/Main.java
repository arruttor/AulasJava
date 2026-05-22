import java.util.Locale;
public class Main{
    public static void main(String[] args) {
        System.out.println("Hello word");
        int y = 32;
        double x = 10.35674;

        System.out.println(y);
        System.out.printf("Hello World, %.2f%n",x);
        Locale.setDefault(Locale.US);
        System.out.printf("Hello World, %.2f%n",x);
        String m = "Maria";
        System.out.printf("%s tem %d anos e %.2f Reais",m,y,x);
    }
}
