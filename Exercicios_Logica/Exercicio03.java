import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.print("Qual a sua idade? ");
        int idade = scan.nextInt();
        
        if (idade > 18) {
            System.out.println("Voce ja pode tirar a carteira de motorista.");
        } else {
            System.out.println("Voce ainda nao pode tirar a carteira.");
        }
        
        scan.close();
    }
}
