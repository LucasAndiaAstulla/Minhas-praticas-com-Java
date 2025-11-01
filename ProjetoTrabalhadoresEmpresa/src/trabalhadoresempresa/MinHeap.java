package trabalhadoresempresa;

import java.util.ArrayList;

class MinHeap {
    private ArrayList<Trabalhador> heap;

    public MinHeap() {
        heap = new ArrayList<>();
    }

    // Método para inserir um trabalhador no heap
    public void insert(Trabalhador trabalhador) {
        heap.add(trabalhador);
        siftUp(heap.size() - 1);
    }

    // Método para retirar o trabalhador com a menor idade
    public Trabalhador extractMin() {
        if (heap.size() == 0) {
            return null; // O heap está vazio
        }
        Trabalhador min = heap.get(0);
        Trabalhador last = heap.remove(heap.size() - 1);
        if (heap.size() > 0) {
            heap.set(0, last);
            siftDown(0);
        }
        return min;
    }

    // Sobe um trabalhador para manter a propriedade do heap
    private void siftUp(int index) {
        while (index > 0) {
            int parentIndex = (index - 1) / 2;
            if (heap.get(index).getIdade() >= heap.get(parentIndex).getIdade()) {
                break;
            }
            // Troca
            Trabalhador temp = heap.get(index);
            heap.set(index, heap.get(parentIndex));
            heap.set(parentIndex, temp);
            index = parentIndex;
        }
    }

    // Desce um trabalhador para manter a propriedade do heap
    private void siftDown(int index) {
        int lastIndex = heap.size() - 1;
        while (index <= lastIndex) {
            int leftChildIndex = index * 2 + 1;
            int rightChildIndex = index * 2 + 2;
            int smallestIndex = index;

            if (leftChildIndex <= lastIndex && heap.get(leftChildIndex).getIdade() < heap.get(smallestIndex).getIdade()) {
                smallestIndex = leftChildIndex;
            }
            if (rightChildIndex <= lastIndex && heap.get(rightChildIndex).getIdade() < heap.get(smallestIndex).getIdade()) {
                smallestIndex = rightChildIndex;
            }
            if (smallestIndex == index) {
                break;
            }
            // Troca
            Trabalhador temp = heap.get(index);
            heap.set(index, heap.get(smallestIndex));
            heap.set(smallestIndex, temp);
            index = smallestIndex;
        }
    }

    void add(Trabalhador trabalhador) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    public Trabalhador getMin() {
        if (heap.size() > 0) {
            return heap.get(0); // Retorna o trabalhador mais jovem
        }
        return null; // Se o heap estiver vazio
    }

}

