public class App {
    public static void main(String[] args) {
        String nome = "Guilherme Camardelli";
        int idade = 17;
        String curso = "Técnico em Informática";
        System.out.println(nome);
        System.out.println(idade);
        System.out.println(curso);
        
        //Condicional
        if (idade >=18){
            System.out.println("pode beber");
        } else {
            System.out.println("não pode beber");
        }
        // Numérica
        double itemPrice = 43.90;
        int quantity = 12;
        double saldo = 165.97;
        System.out.println("Quantidade: " + quantity);
        System.out.println("Preço Unitário: " + itemPrice);
        System.out.println("Saldo: " + saldo);

        if (itemPrice < saldo){
            System.out.println("pode comprar");
        } else {
            System.out.println("Saldo indisponível");
        }
    }
}