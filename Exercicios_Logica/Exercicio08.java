import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Digite o valor do raio da circunferencia: ");
        double raio = sc.nextDouble();
        
        // calculando a area
        double area = Math.PI * (raio * raio);
        
        System.out.println("A area calculada e: " + area);
        
        sc.close();
    }
}
