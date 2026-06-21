import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {

       Scanner sc = new Scanner(System.in);

    while (true) {
        double num1;
        char operacao;
        double num2;
        double resultado = 0; 

        System.out.println("\n ---CALCULADORA ---"); 

        // entrada de dados
        System.out.println("Digite o primeiro número: ");
        num1 = sc.nextDouble();

        System.out.println("Escolha a operação (+, -, *, /) ou 's' para sair: ");
        operacao = sc.next().charAt(0);

        //opção de saída
        if (operacao == 's' || operacao == 'S'){
            System.out.println("Encerrando...");
            break;
        }
        
        System.out.print("Digite o segundo número: ");
        num2 = sc.nextDouble();
        
        // Calculando
        
        switch (operacao) {
            case '+':
                resultado = num1 + num2;
                break;
            case '-':
                resultado = num1 - num2;
                break;
            case '*':
                resultado = num1 * num2;
                break;
            case '/':
                if (num2 != 0) {
                    resultado = num1 / num2;
                } else {
                    System.out.println("Erro: divisão por zero!");
                    return;
                }
                break;

            default:
                System.out.println("Operação inválida!");
                continue; // volta pro início

    }

        //saída
         System.out.println("Resultado: " + resultado);
    }               

    sc.close();
            
        }    

    }