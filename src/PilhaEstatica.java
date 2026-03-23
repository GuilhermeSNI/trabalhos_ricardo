public class PilhaEstatica {
    private int[] elementos;
    private int topo;
    private int capacidade;

    public PilhaEstatica(int tamanho) {
        this.capacidade = tamanho;
        this.elementos = new int[tamanho];
        this.topo = -1;
    }

    public boolean estaCheia() {
        return topo == capacidade - 1;
    }

    public boolean estaVazia() {
        return topo == -1;
    }

    public void empilhar(int valor) {
        if (estaCheia()) {
            System.out.println("Pilha cheia");
            return;
        }
        elementos[++topo] = valor;
    }

    public int desempilhar() {
        if (estaVazia()) {
            System.out.println("Erro: Pilha vaziak");
            return -1;
        }
        return elementos[topo--];
    }

    public int consultarTopo() {
        if (estaVazia()) {
            return -1;
        }
        return elementos[topo];
    }
    public void exibir() {
        if (estaVazia()) {
            System.out.println("Pilha esta vazia");
            return;
        }
        System.out.print("Pilha (Base -> Topo): ");
        for (int i = 0; i <= topo; i++) {
            System.out.print(elementos[i] + " ");
        }
        System.out.println();
    }
}