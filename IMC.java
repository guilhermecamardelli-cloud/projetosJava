import java.util.Scanner;
public class IMC {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu peso: ");
        double peso = sc.nextDouble();
        System.out.print("Digite sua altura: ");
        double altura = sc.nextDouble();

        double resultado = (peso / (altura) * (altura));

        if(resultado < 18.5){
            System.out.print("IMC baixo");
        } else if(resultado >= 18.5 && resultado <= 25) {
            System.out.print("IMC normal");
        } else if(resultado > 25) {
            System.out.print("Sobrepeso");
        }
        
        sc.close();
    }

}