import java.util.Scanner;

public class ListaConvidados {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String nomesColetados = "";

        while (true) {

             System.out.println(" Digite o nome do convidado (ou 'ver' para visualizar a lista, 'fim' para terminar) :");

            String nome = scanner.nextLine().trim();

                if (nome.equalsIgnoreCase("fim")) {
                    break;
                } else if (nome.equalsIgnoreCase("ver")) {
                    // Trata o comando VER primeiro.
                    System.out.println("Nomes adicionados:" + nomesColetados);
                } else if (nomesColetados.isEmpty()) {
                    // Trata o PRIMEIRO nome.
                    nomesColetados += nome;
                } else {
                    // Trata todos os OUTROS nomes.
                    nomesColetados += ", " + nome;
                }


        }
        scanner.close();
    }
}
