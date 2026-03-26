import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BlocoDeNotas bloco = new BlocoDeNotas();

        int opcao = -1;

        while (opcao != 6) {

            System.out.println("\n--- BLOCO DE NOTAS ---");
            System.out.println("1. Adicionar anotação");
            System.out.println("2. Editar anotação");
            System.out.println("3. Remover anotação");
            System.out.println("4. Buscar anotação");
            System.out.println("5. Listar anotações");
            System.out.println("6. Sair");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(sc.nextLine());

                switch (opcao) {

                    case 1:
                        System.out.print("Texto: ");
                        bloco.adicionar(sc.nextLine());
                        System.out.println("Anotação adicionada!");
                        break;

                    case 2:
                        System.out.print("ID: ");
                        int idEdit = Integer.parseInt(sc.nextLine());
                        System.out.print("Novo texto: ");
                        bloco.editar(idEdit, sc.nextLine());
                        System.out.println("Editado com sucesso!");
                        break;

                    case 3:
                        System.out.print("ID: ");
                        int idRemover = Integer.parseInt(sc.nextLine());
                        bloco.remover(idRemover);
                        System.out.println("Removido (lógico)!");
                        break;

                    case 4:
                        System.out.print("Buscar: ");
                        List<Anotacoes> busca = bloco.buscar(sc.nextLine());
                        for (Anotacoes a : busca) {
                            System.out.println(a);
                        }
                        break;

                    case 5:
                        List<Anotacoes> lista = bloco.listar();
                        for (Anotacoes a : lista) {
                            System.out.println(a);
                        }
                        break;

                    case 6:
                        System.out.println("Saindo...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Erro: entrada inválida!");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        sc.close();
    }
}