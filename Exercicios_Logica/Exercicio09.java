import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Valor da hora-aula: ");
        double valorHora = scanner.nextDouble();
        
        System.out.print("Horas trabalhadas no mes: ");
        int horas = scanner.nextInt();
        
        System.out.print("Percentual do INSS (%): ");
        double percInss = scanner.nextDouble();
        
        double salarioBruto = valorHora * horas;
        double desconto = salarioBruto * (percInss / 100);
        double salarioLiquido = salarioBruto - desconto;
        
        System.out.println("Salario Liquido: " + salarioLiquido);
        
        scanner.close();
    }
}
