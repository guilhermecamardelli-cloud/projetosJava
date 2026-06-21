import java.util.Scanner;

public class cnh {
    public static void main(String[] args) {

        // recebe ano atual e ano de nascimento
        Scanner sc = new Scanner(System.in);
        int anoAtual = 2026;
        int anoNascimento;

        System.out.println("digite seu ano de nascimento: ");
        anoNascimento = sc.nextInt();

        // while
        while(anoNascimento > anoAtual) {
            System.out.println("Ano inválido");
            System.out.println("Digite novamente seu ano de nascimento: ");
            anoNascimento = sc.nextInt();
        
        }

        // calculo idade
        int idade = (anoAtual - anoNascimento);

        // condicional

               if(idade >= 18) {
            System.out.print("Pode dirigir");
        }else {
            System.out.print("Não pode dirigir");
        }
        sc.close();
       

        
    }
}