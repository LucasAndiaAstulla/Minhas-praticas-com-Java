package trabalhadoresempresa;

import java.util.ArrayList;

public class Empresa {
    private AVLTree arvoreTrabalhadoras;
    private MinHeap heapTrabalhadores;
    private ArrayList<Trabalhador> trabalhadores;

    public Empresa(ArrayList<Trabalhador> trabalhadores) {
        this.arvoreTrabalhadoras = new AVLTree();
        this.heapTrabalhadores = new MinHeap();
        this.trabalhadores = trabalhadores;
    }

    public void processarTrabalhadores() {
        for (Trabalhador trabalhador : trabalhadores) {
            // Inserir trabalhadoras (sexo feminino) na árvore AVL
            if (trabalhador.getSexo() == 'F') {
                arvoreTrabalhadoras.insert(trabalhador);
            }
            // Inserir todos os trabalhadores no Min-Heap (prioridade baseada em idade)
            heapTrabalhadores.insert(trabalhador);
        }
        System.out.println("Processamento completo: Trabalhadoras inseridas na AVL e todos os trabalhadores na Min-Heap.");
    }

    public ArrayList<Trabalhador> getTrabalhadorasEmOrdem() {
        return arvoreTrabalhadoras.inOrder();
    }

    public ArrayList<Trabalhador> getTodosTrabalhadoresPorPrioridade() {
        ArrayList<Trabalhador> result = new ArrayList<>();
        Trabalhador trabalhador;
        while ((trabalhador = heapTrabalhadores.extractMin()) != null) {
            result.add(trabalhador);
        }
        return result;
    }
}
