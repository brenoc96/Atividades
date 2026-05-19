import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        System.out.print("Nota da prova 1: ");
        double p1 = in.nextDouble();
        
        System.out.print("Nota da prova 2: ");
        double p2 = in.nextDouble();
        
        System.out.print("Nota do trabalho: ");
        double trab = in.nextDouble();
        
        double media = (p1 + p2 + trab) / 3;
        
        if (media >= 7.0) {
            System.out.println("aprovado");
        } else {
            System.out.println("reprovado");
        }
        
        in.close();
    }
}
