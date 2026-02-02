import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> usuarios = new ArrayList<>();
        boolean a = true;
        System.out.println("Seja bem vindo ao menu");

        while (a) {
            System.out.println("\n1 - Criar usuário");
            System.out.println("2 - Editar usuário");
            System.out.println("3 - Excluir usuário");
            System.out.println("4 - Listar usuários");
            System.out.println("5 - Sair");

            String input = sc.nextLine();

            switch (input) {

                case "1":
                    System.out.print("Digite o nome do novo usuário: ");
                    String nome = sc.nextLine();
                    usuarios.add(nome);
                    break;

                case "2":
                    System.out.println("Digite o ID do usuário que deseja editar: ");
                    int idEditado = Integer.parseInt(sc.nextLine());
                    if (idEditado >= 1 && idEditado <= usuarios.size()){
                        System.out.println("Digite o nome do usuário editado: ");
                        String usuarioEditado = sc.nextLine();
                        usuarios.set(idEditado - 1, usuarioEditado);
                    }
                    else{
                        System.out.println("Id inválido");
                    }
                    break;


                case "3":
                    System.out.print("Digite o ID do usuário que deseja excluir: ");
                    int idExcluido = Integer.parseInt(sc.nextLine());

                    if (idExcluido >= 1 && idExcluido <= usuarios.size()) {
                        usuarios.remove(idExcluido - 1);
                        System.out.println("Usuário removido com sucesso!");
                    } else {
                        System.out.println("ID inválido!");
                    }
                    break;

                case "4":
                    imprimir(usuarios);
                    break;

                case "5":
                    System.out.println("Saindo...");
                    a = false;

            }
        }
    }

    public static void imprimir(ArrayList<String> usuarios) {
        for (int id = 1; id <= usuarios.size(); id++) {
            System.out.println("ID: " + id + " | Nome: " + usuarios.get(id - 1));
        }
    }
}
