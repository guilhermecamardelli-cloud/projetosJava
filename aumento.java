import java.util.Scanner;
public class aumento {
    public static void main(String [] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite seu salário: ");
        double salario = sc.nextDouble();

        if(salario < 1500){
            double aumento = salario * 0.01;
            double novoSalario = salario + aumento;
            System.out.print("Novo salario:" + novoSalario);
        }else {
            System.out.print("Não há aumento");

        }
    sc.close();       

        

    

    }
}