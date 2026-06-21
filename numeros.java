import java.util.Scanner;

public class numeros {
    public static void main(String[] args) {

        // recebendo o valor numerico
        Scanner sc = new Scanner(System.in);
        int numero;
        System.out.println("Digite um número: ");
        numero = sc.nextInt();

        //condicional
        if (numero >= 0) {
        
        System.out.println("Número positivo");
        } else {
            System.out.println("número negativo");
            
        }
        sc.close();
    }
}