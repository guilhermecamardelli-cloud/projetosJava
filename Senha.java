import java.util.Scanner;
public class Senha {
    public static void main(String [] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a senha: ");
        String senha = sc.nextLine();
        

        if (senha.equals("1234")) {
            System.out.print("Acesso liberado");
        }else {
            System.out.print("Acesso negado.");
        }
        sc.close();
    }
}
    
   

        