
public class ArvoreBinaria {

    No raiz;

    public void inserir(int valor) {
        raiz = inserirRecursivo(raiz, valor);
    }

    private No inserirRecursivo(No atual, int valor) {

        if (atual == null) {
            return new No(valor);
        }

        if (valor < atual.valor) {
            atual.esquerda = inserirRecursivo(atual.esquerda, valor);
        } else if (valor > atual.valor) {
            atual.direita = inserirRecursivo(atual.direita, valor);
        }

        return atual;
    }

    public int encontrarMenor() {

        if (raiz == null) {
            throw new RuntimeException("Arvore vazia!");
        }

        No atual = raiz;

        while (atual.esquerda != null) {
            atual = atual.esquerda;
        }

        return atual.valor;
    }

    public void listar() {
        listarRecursivo(raiz);
    }

    private void listarRecursivo(No atual) {

        if (atual != null) {
            listarRecursivo(atual.esquerda);
            System.out.print(atual.valor + " ");
            listarRecursivo(atual.direita);
        }
    }
}
