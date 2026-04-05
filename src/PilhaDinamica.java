public class PilhaDinamica {
    private class No {
        int dado;
        No proximo;

        No(int dado) {
            this.dado = dado;
            this.proximo = null;
        }
    }

    private No topo;
    private int tamanho;

    public PilhaDinamica() {
        this.topo = null;
        this.tamanho = 0;
    }

    public boolean estaVazia() {
        return topo == null;
    }
    public void empilhar(int valor) {
        No novoNo = new No(valor);
        novoNo.proximo = topo;
        topo = novoNo;
        tamanho++;
    }
    public int desempilhar() {
        if (estaVazia()) {
            System.out.println("Erro: Pilha vazia!");
            return -1;
        }
        int valorRetorno = topo.dado;
        topo = topo.proximo;
        tamanho--;
        return valorRetorno;
    }
    public int consultarTopo() {
        if (estaVazia()) return -1;
        return topo.dado;
    }

    public int getTamanho() {
        return this.tamanho;
    }

    public void exibir() {
        if (estaVazia()) {
            System.out.println("Pilha vazia.");
            return;
        }
        No atual = topo;
        System.out.print("Pilha (Topo -> Base): ");
        while (atual != null) {
            System.out.print(atual.dado + " > ");
            atual = atual.proximo;
        }
        System.out.println("vazio");
    }
}