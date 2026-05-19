import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.print("Digite o primeiro valor: ");
        double val1 = teclado.nextDouble();
        
        System.out.print("Digite o segundo valor: ");
        double val2 = teclado.nextDouble();
        
        double soma = val1 + val2;
        
        if (soma >= 10) {
            soma = soma + 5;
        } else {
            soma = soma - 7;
        }
        
        System.out.println("Resultado final: " + soma);
        
        teclado.close();
    }
}
