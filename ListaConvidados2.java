import java.util.Scanner;

public class ListaConvidados2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String nomesColetados = "";

        System.out.println("--- Gerenciador de Lista de Convidados ---");

        while (true) {
            System.out.println("\nDigite o nome do convidado (ou 'ver' para visualizar, 'fim' para terminar):");

            // O .trim() já remove espaços em branco acidentais
            String nome = scanner.nextLine().trim();

            // 1. Condição de Saída
            if (nome.equalsIgnoreCase("fim")) {
                System.out.println("Encerrando a coleta. Lista final: " + (nomesColetados.isEmpty() ? "Nenhuma pessoa adicionada." : nomesColetados));
                break;
            }

            // 2. Condição de Visualização
            else if (nome.equalsIgnoreCase("ver")) {
                String listaFormatada = nomesColetados.isEmpty() ? "A lista está vazia." : nomesColetados;
                System.out.println(">> Nomes adicionados: " + listaFormatada);
            }

            // 3. Condição para evitar duplicatas (usando o método String.contains)
            else if (nomesColetados.toLowerCase().contains(nome.toLowerCase())) {
                System.out.println("⚠️ O nome '" + nome + "' já está na lista!");
            }

            // 4. Adiciona o PRIMEIRO nome (sem vírgula)
            else if (nomesColetados.isEmpty()) {
                nomesColetados += nome;
                System.out.println("Adicionado: " + nome);
            }

            // 5. Adiciona os PRÓXIMOS nomes (com vírgula)
            else {
                nomesColetados += ", " + nome;
                System.out.println("Adicionado: " + nome);
            }
        }

        scanner.close();
        System.out.println("--- Programa Finalizado ---");
    }
}
