import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Distancia para a fazenda (km): ");
        double distancia = sc.nextDouble();
        
        System.out.print("Preco do litro da gasolina: ");
        double preco = sc.nextDouble();
        
        double litros = distancia / 12.0;
        double custoTotal = litros * preco;
        
        System.out.println("Quantidade de gasolina necessaria: " + litros + " litros");
        System.out.println("Custo total da viagem: R$ " + custoTotal);
        
        sc.close();
    }
}
