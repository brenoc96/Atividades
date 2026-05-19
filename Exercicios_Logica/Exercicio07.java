import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.print("Informe seu peso (kg): ");
        double peso = teclado.nextDouble();
        
        System.out.print("Informe sua altura (m): ");
        double altura = teclado.nextDouble();
        
        double imc = peso / (altura * altura);
        
        if (imc > 30) {
            System.out.println("Voce esta obeso (IMC: " + imc + ")");
        } else {
            System.out.println("Voce nao esta obeso (IMC: " + imc + ")");
        }
        
        teclado.close();
    }
}
