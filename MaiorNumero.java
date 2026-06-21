import java.util.Scanner;

public class MaiorNumero {
    public static void main(String[] args) {
    
    //recebe valores de x e y
    Scanner sc = new Scanner(System.in);
    double x; // x
    double y; // y
    System.out.print("digite um número: ");
    x = sc.nextDouble();
    System.out.print("digite outro número: ");
    y = sc.nextDouble();

    // condicional
    if(x > y) {
    System.out.println("x>y");    
    } else {
        System.out.println("y>x");

    }
    sc.close();
}

}