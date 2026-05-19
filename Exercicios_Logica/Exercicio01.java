import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        System.out.print("Informe as horas trabalhadas no mes: ");
        int horasTrabalhadas = entrada.nextInt();
        
        // ele ganha 20 por hora
        double salario = horasTrabalhadas * 20.0;
        
        System.out.println("O salario desse mes e: R$ " + salario);
        
        entrada.close();
    }
}
