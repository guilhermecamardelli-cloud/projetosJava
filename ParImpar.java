import java.util.Scanner;

public class ParImpar {
    public static void main(String[] args) {

        // recebendo o valor numérico
        Scanner sc = new Scanner(System.in);
        int numero;
        System.out.println("Digite um número: ");
        numero = sc.nextInt();

        // condicional
        if(numero % 2 == 0) {
            System.out.println("É par");

        } else {
            System.out.println("É ímpar");
            
        }
        
        sc.close();
    }
}