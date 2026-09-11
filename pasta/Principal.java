package pasta;
import java.util.List;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        UsuarioDAO usuarioDAO = new UsuarioDAO();

        int opcao;

        do {

            System.out.println("\n==============================");
            System.out.println("       MENU DE USUÁRIOS");
            System.out.println("==============================");
            System.out.println("1 - Listar");
            System.out.println("2 - Inserir");
            System.out.println("3 - Excluir");
            System.out.println("4 - Atualizar");
            System.out.println("5 - Sair");
            System.out.println("==============================");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    System.out.println("\n--- LISTAR USUÁRIOS ---");

                    List<Usuario> usuarios = usuarioDAO.listar();

                    if (usuarios.isEmpty()) {
                        System.out.println("Nenhum usuário cadastrado.");
                    } else {
                        for (Usuario usuario : usuarios) {
                            System.out.println(usuario);
                        }
                    }

                    break;

                case 2:
                    System.out.println("\n--- INSERIR USUÁRIO ---");

                    System.out.print("Código: ");
                    String codigo = scanner.nextLine();

                    System.out.print("Login: ");
                    String login = scanner.nextLine();

                    System.out.print("Senha: ");
                    String senha = scanner.nextLine();

                    System.out.print("Sexo (M/F): ");
                    String sexo = scanner.nextLine();

                    Usuario novoUsuario = new Usuario(
                            codigo,
                            login,
                            senha,
                            sexo
                    );

                    usuarioDAO.inserir(novoUsuario);

                    break;

                case 3:
                    System.out.println("\n--- EXCLUIR USUÁRIO ---");

                    System.out.print("Digite o código do usuário: ");
                    String codigoExcluir = scanner.nextLine();

                    usuarioDAO.excluir(codigoExcluir);

                    break;

                case 4:
                    System.out.println("\n--- ATUALIZAR USUÁRIO ---");

                    System.out.print("Digite o código do usuário: ");
                    String codigoAtualizar = scanner.nextLine();

                    System.out.print("Novo login: ");
                    String novoLogin = scanner.nextLine();

                    System.out.print("Nova senha: ");
                    String novaSenha = scanner.nextLine();

                    System.out.print("Novo sexo (M/F): ");
                    String novoSexo = scanner.nextLine();

                    Usuario usuarioAtualizado = new Usuario(
                            codigoAtualizar,
                            novoLogin,
                            novaSenha,
                            novoSexo
                    );

                    usuarioDAO.atualizar(usuarioAtualizado);

                    break;

                case 5:
                    System.out.println("\nPrograma encerrado.");
                    break;

                default:
                    System.out.println("\nOpção inválida!");
                    break;
            }

        } while (opcao != 5);

        scanner.close();
    }
}