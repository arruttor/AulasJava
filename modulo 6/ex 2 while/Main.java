
import java.util.Scanner;

class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x, y;
        do { 
            x = sc.nextInt();
            y = sc.nextInt();
            if(x > 0 && y > 0)
                System.out.println("quadrante 1");
            else if(x < 0 && y > 0)
                System.out.println("quadrante 2");
            else if(x < 0 && y < 0)
                System.out.println("quadrante 3");
            else if(x > 0 && y < 0)
                System.out.println("quadrante 4");
        } while (x != 0 && y != 0);
    }
}