public class Main {
    public static void main(String[] args) {
        System.out.println("Pilha Estática");
        PilhaEstatica pe = new PilhaEstatica(5);
        pe.empilhar(10);
        pe.empilhar(20);
        pe.exibir();
        System.out.println("Desempilhado: " + pe.desempilhar());
        pe.exibir();

        System.out.println("\n Pilha Dinâmica");
        PilhaDinamica pd = new PilhaDinamica();
        pd.empilhar(100);
        pd.empilhar(200);
        pd.empilhar(300);
        pd.exibir();
        System.out.println("Topo atual: " + pd.consultarTopo());
        pd.desempilhar();
        pd.exibir();
    }
}