import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        var scanner = new Scanner(System.in);
        var nome = "";

        /*while(!nome.equalsIgnoreCase("exit")) {
            System.out.println("Informe um nome: ");
            nome = scanner.next();
            System.out.println(nome);
        }*/

        do{
            System.out.println("Informe um nome: ");
            nome = scanner.next();
            System.out.println(nome);

        }while(!nome.equalsIgnoreCase("exit"));

    }
}
