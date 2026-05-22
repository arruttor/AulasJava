
import java.util.Scanner;

class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x;
        System.out.print("digite a senha");
        x = sc.nextInt();

        
        while (x!= 2002){
            System.out.println("Senha Invalida");
            System.out.print("digite a senha novamente");
            x = sc.nextInt();
        }
        System.out.println("Acesso Permitido");

    }
}