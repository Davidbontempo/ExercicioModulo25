import java.util.Scanner;

public class CadastroUsuario {

    public static void cadastroUsuario(String nome, int idade) throws IdadeInvalidaException {
        if (idade < 18) {
            throw new IdadeInvalidaException("Erro no cadastro: O usuário precisa ser maior de idade (18 anos ou mais) para se cadastrar.");
        }
        System.out.println("Usuário " + nome + ", foi cadastrado com sucesso!");
    }

    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("=================================");
            System.out.println("Bem vindo ao sistema de cadastro!");
            System.out.println("=================================\n");

            System.out.println("Digite o nome do usuário: ");
            String nome = scanner.nextLine();

            System.out.println("Digite a idade deste usuário: ");
            int idade = scanner.nextInt();

            cadastroUsuario(nome, idade);

        } catch (IdadeInvalidaException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Fim do programa. Processo de cadastro finalizado!");
            scanner.close();
        }
    }
}
