import java.util.Scanner;

public class Area {
    public static void main(String[] args) {

        // base
        Scanner sc = new Scanner(System.in);
        double base;
        System.out.println("Informe o valor da base: ");
        base = sc.nextDouble(); 
        
        // condicional base
        if(base <= 0) {
            System.out.println("Erro");
        }else {
             
            double altura;
            System.out.println("Informe o valor da altura: ");
            altura = sc.nextDouble();
            
                // condicional altura
                if(altura <= 0) {
                    System.out.println("Erro");
                    
                }else {
                    double resultado = base * altura;
                    System.out.print("Resultado: " + resultado );

            
                }
        }
        sc.close();
    }
}
    
