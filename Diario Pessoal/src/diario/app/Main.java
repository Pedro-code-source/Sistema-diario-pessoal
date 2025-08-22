package diario.app;

import diario.factory.EntradaFactory;
import diario.model.EntradaDiario;
import diario.observer.LogObserver;
import diario.repository.RepositorioDiario;
import diario.strategy.BuscaPorTag;
import diario.strategy.BuscaPorTitulo;
import diario.strategy.BuscaStrategy;

import java.util.*;

/*
 * Classe principal da aplicação.
 * Responsável pela interação com o usuário via console.
 * Demonstra a utilização dos padrões:
 * - Factory: criação de entradas via EntradaFactory
 * - Singleton + Observer: acesso ao RepositorioDiario e notificações
 * - Strategy: buscas por título ou tag
 */
public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        RepositorioDiario repo = RepositorioDiario.getInstancia();
        repo.registrarObserver(new LogObserver());

        while (true) {
            System.out.println("\n==== Diário Pessoal ====");
            System.out.println("1. Criar entrada");
            System.out.println("2. Listar entradas");
            System.out.println("3. Buscar por título");
            System.out.println("4. Buscar por tag");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> criarEntrada(repo);
                case 2 -> listarEntradas(repo);
                case 3 -> buscarEntradas(repo, new BuscaPorTitulo());
                case 4 -> buscarEntradas(repo, new BuscaPorTag());
                case 0 -> {
                    System.out.println("Saindo...");
                    return;
                }
                default -> System.out.println("Opção inválida!");
            }
        }
    }

    private static void criarEntrada(RepositorioDiario repo) {
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Conteúdo: ");
        String conteudo = scanner.nextLine();
        System.out.print("Tags (separadas por vírgula): ");
        String[] tagsArray = scanner.nextLine().split(",");
        List<String> tags = Arrays.asList(tagsArray);

        EntradaDiario entrada = EntradaFactory.criarEntrada(titulo, conteudo, tags);
        repo.adicionarEntrada(entrada);
    }

    private static void listarEntradas(RepositorioDiario repo) {
        System.out.println("\n--- Entradas ---");
        for (EntradaDiario e : repo.getEntradas()) {
            System.out.println(e);
        }
    }

    private static void buscarEntradas(RepositorioDiario repo, BuscaStrategy strategy) {
        System.out.print("Digite o termo de busca: ");
        String termo = scanner.nextLine();

        List<EntradaDiario> resultados = strategy.buscar(repo.getEntradas(), termo);

        if (resultados.isEmpty()) {
            System.out.println("Nenhuma entrada encontrada.");
        } else {
            resultados.forEach(System.out::println);
        }
    }
}
