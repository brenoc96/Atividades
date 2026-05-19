import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        
        System.out.print("Digite o primeiro numero: ");
        int n1 = leitor.nextInt();
        
        System.out.print("Digite o segundo numero: ");
        int n2 = leitor.nextInt();
        
        if (n1 > n2) {
            System.out.println("O maior numero e: " + n1);
        } else if (n2 > n1) {
            System.out.println("O maior numero e: " + n2);
        } else {
            System.out.println("Os numeros sao iguais.");
        }
        
        leitor.close();
    }
}
