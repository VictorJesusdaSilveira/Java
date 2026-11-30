import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        var scanner = new Scanner(System.in);

        System.out.println("Informe o seu nome: ");
        var nome = scanner.next();

        System.out.println("Informe a sua idade: ");
        var idade = scanner.nextInt();

        System.out.println("Você é emancipado? (s/n)");
        var emancipado = scanner.next().equalsIgnoreCase("s");

        if(idade >= 18){
            System.out.printf("%s, você têm %d anos e pode dirigir \n", nome, idade);
        }else if(idade >= 16 && emancipado){
            System.out.printf("%s, apesar de você ter %d anos, você é emancipado, portanto pode dirigir \n", nome, idade);
        }else{
            System.out.printf("%s, você não pode dirigir \n", nome);
        }

        System.out.println("Fim da execução!");
    }
}
