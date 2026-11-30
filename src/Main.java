
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        ArvoreBinaria arvore = new ArvoreBinaria();

        int valor;

        System.out.println("=== ARVORE BINARIA ===");

        System.out.println("Digite os valores.");
        System.out.println("Digite -1 para finalizar.");

        while (true) {

            System.out.print("Digite um valor: ");
            valor = entrada.nextInt();

            if (valor == -1) {
                break;
            }

            arvore.inserir(valor);
        }

        System.out.println("\nValores armazenados na arvore:");
        arvore.listar();

        System.out.println("\n\nMenor valor da arvore: "
                + arvore.encontrarMenor());

        entrada.close();
    }
}
