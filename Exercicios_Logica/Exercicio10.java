import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        System.out.print("Valor 1: ");
        int v1 = s.nextInt();
        
        System.out.print("Valor 2: ");
        int v2 = s.nextInt();
        
        int soma = v1 + v2;
        
        if (soma > 10) {
            System.out.println("Resultado da soma: " + soma);
        }
        
        s.close();
    }
}
