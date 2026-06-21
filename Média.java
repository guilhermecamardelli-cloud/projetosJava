import java.util.Scanner;

public class Média {
    public static void main(String [] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.println("Digite nota 1: ");
        double nota1 = sc.nextDouble();
        System.out.println("Digite nota 2: ");
        double nota2 = sc.nextDouble();

        double media = (nota1 + nota2) / 2;
        System.out.println("Média = " + media);
        



    }
}