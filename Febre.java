import java.util.Scanner;
public class Febre {
    public static void main(String[] args){

         Scanner sc = new Scanner(System.in);
         System.out.print("Digite a temperatura: ");

         double temperatura = sc.nextDouble();

         if(temperatura > 37.5){
            System.out.print("ALERTA DE FEBRE!");

         }else{
            System.out.print("Saudável!");
         }
    sc.close();
    }

}