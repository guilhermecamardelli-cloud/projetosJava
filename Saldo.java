import java.util.Scanner;
public class Saldo {
    public static void main(String [] args) {
         
        Scanner sc = new Scanner(System.in);
        double saldo = 1000;
        double valor = 674;

        System.out.println(saldo);
        System.out.println(valor);
        

        double novoSaldo = saldo - valor;
         System.out.println(novoSaldo);

         sc.close();

    }

}
   