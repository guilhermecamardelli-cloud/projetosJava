import java.util.Arrays;
public class statusAluno {
    public static void main(String[] args) {

        double[] notas = {9.4, 7.3, 6.9, 8};
        double mediaNotas = Arrays.stream(notas).average().getAsDouble();

        if(mediaNotas >= 7){
            System.out.print("Aprovado.");
        } else if(mediaNotas < 7 && mediaNotas >= 4){
            System.out.print("Recuperação.");
        } else if(mediaNotas < 4){
            System.out.print("Reprovado.");
        }
        
    }
}