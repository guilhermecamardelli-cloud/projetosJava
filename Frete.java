import java.util.Scanner;
public class Frete {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        System.out.print("Digite o valor da compra: ");
        double valorCompra = sc.nextDouble();

        if(valorCompra > 150){
            System.out.print("Frete Grátis!");

        }else{
            double frete = valorCompra * 0.3;
            double valorTotal = valorCompra + frete;
            System.out.print("Novo valor: " + valorTotal);
        }
    sc.close();
    }
}