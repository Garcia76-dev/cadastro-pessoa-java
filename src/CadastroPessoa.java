import java.util.Locale;
import java.util.Scanner;

public class CadastroPessoa {

    public static void main(String[] args) {
        // Locale pt-BR: números decimais são digitados com vírgula (ex.: 1,75)
        Locale.setDefault(Locale.forLanguageTag("pt-BR"));
        Scanner scanner = new Scanner(System.in);

        // 1. Mensagem de boas-vindas
        System.out.println("=========================================");
        System.out.println("   Bem-vindo(a) ao Sistema de Cadastro!  ");
        System.out.println("=========================================");
        System.out.println("Por favor, informe os dados solicitados abaixo.");
        System.out.println();

        // 2 e 3. Solicitação e leitura dos dados, cada um com seu tipo
        System.out.print("Nome completo: ");
        String nomeCompleto = scanner.nextLine();

        // CPF é texto: pode ter zeros à esquerda, pontos e traço
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();

        System.out.print("Idade: ");
        int idade = scanner.nextInt();

        System.out.print("Peso em kg (ex.: 70,5): ");
        double peso = scanner.nextDouble();

        System.out.print("Altura em metros (ex.: 1,75): ");
        double altura = scanner.nextDouble();
        scanner.nextLine(); // descarta a quebra de linha deixada pelo nextDouble()

        System.out.print("Estado civil: ");
        String estadoCivil = scanner.nextLine();

        // 4. Exibição dos dados recebidos
        System.out.println();
        System.out.println("=========================================");
        System.out.println("          Dados cadastrados              ");
        System.out.println("=========================================");
        System.out.println("Nome completo: " + nomeCompleto);
        System.out.println("CPF: " + cpf);
        System.out.println("Idade: " + idade + " anos");
        System.out.printf("Peso: %.2f kg%n", peso);
        System.out.printf("Altura: %.2f m%n", altura);
        System.out.println("Estado civil: " + estadoCivil);
        System.out.println("=========================================");
        System.out.println("Cadastro realizado com sucesso. Obrigado!");

        scanner.close();
    }
}
