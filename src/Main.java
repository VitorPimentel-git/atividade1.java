import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.printf("Seja bem vindo ao menu\n");
        System.out.println("1 - Criar usuário");
        System.out.println("2 - Editar usuário");
        System.out.println("3 - Excluir usuário");
        System.out.println("4 - Listar usuários");
        System.out.println("5 - Sair");

        String input = sc.nextLine();
        System.out.println("\n");

        ArrayList<String> usuarios = new ArrayList<>();

        switch(input){
            case "1":
            System.out.println("Digite o nome do novo usuário: ");
            String nome = sc.nextLine();
            usuarios.add(nome);
        }



    }
}