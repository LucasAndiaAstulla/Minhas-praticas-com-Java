package trabalhadoresempresa;

import java.awt.List;
import java.util.ArrayList;

class AVLNode {
    Trabalhador trabalhador;
    AVLNode left, right;
    int height;

    public AVLNode(Trabalhador trabalhador) {
        this.trabalhador = trabalhador;
        this.height = 1; // Novo nó é inicialmente adicionado à altura 1
    }
}

class AVLTree {
    private AVLNode root;


    // Método para inserir um trabalhador na árvore AVL
    public void insert(Trabalhador trabalhador) {
        root = insert(root, trabalhador);
    }

    private AVLNode insert(AVLNode node, Trabalhador trabalhador) {
        // 1. Realiza a inserção normal na árvore binária
        if (node == null) {
            return new AVLNode(trabalhador);
        }

        if (trabalhador.compareTo(node.trabalhador) < 0) {
            node.left = insert(node.left, trabalhador);
        } else {
            node.right = insert(node.right, trabalhador);
        }

        // 2. Atualiza a altura do nó ancestral
        node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));

        // 3. Obter o fator de balanceamento
        int balance = getBalance(node);

        // Se o nó ficar desbalanceado, então existem 4 casos

        // Caso esquerdo esquerdo
        if (balance > 1 && trabalhador.compareTo(node.left.trabalhador) < 0) {
            return rightRotate(node);
        }

        // Caso direito direito
        if (balance < -1 && trabalhador.compareTo(node.right.trabalhador) > 0) {
            return leftRotate(node);
        }

        // Caso esquerdo direito
        if (balance > 1 && trabalhador.compareTo(node.left.trabalhador) > 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Caso direito esquerdo
        if (balance < -1 && trabalhador.compareTo(node.right.trabalhador) < 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }
    
    // Método para carregar dados de trabalhadores
    public void carregar(ArrayList<Trabalhador> trabalhadores) {
        // Limpa a árvore antes de carregar novos dados (opcional)
        root = null; // Ou outro método para reiniciar a árvore

        // Insere cada trabalhador na árvore AVL
        for (Trabalhador trabalhador : trabalhadores) {
            insert(trabalhador);
        }

        // Opcional: Exibir mensagem de carregamento bem-sucedido
        System.out.println("Dados carregados com sucesso!");
    }

    // Rotação para a direita
    private AVLNode rightRotate(AVLNode y) {
        AVLNode x = y.left;
        AVLNode T2 = x.right;

        // Realiza a rotação
        x.right = y;
        y.left = T2;

        // Atualiza as alturas
        y.height = Math.max(getHeight(y.left), getHeight(y.right)) + 1;
        x.height = Math.max(getHeight(x.left), getHeight(x.right)) + 1;

        // Retorna o novo nó raiz
        return x;
    }

    // Rotação para a esquerda
    private AVLNode leftRotate(AVLNode x) {
        AVLNode y = x.right;
        AVLNode T2 = y.left;

        // Realiza a rotação
        y.left = x;
        x.right = T2;

        // Atualiza as alturas
        x.height = Math.max(getHeight(x.left), getHeight(x.right)) + 1;
        y.height = Math.max(getHeight(y.left), getHeight(y.right)) + 1;

        // Retorna o novo nó raiz
        return y;
    }

    // Retorna a altura do nó
    private int getHeight(AVLNode node) {
        if (node == null) {
            return 0;
        }
        return node.height;
    }

    // Obtém o fator de balanceamento
    private int getBalance(AVLNode node) {
        if (node == null) {
            return 0;
        }
        return getHeight(node.left) - getHeight(node.right);
    }

    // Método para travessia em ordem (crescente)
    public ArrayList<Trabalhador> inOrder() {
        ArrayList<Trabalhador> result = new ArrayList<>();
        inOrder(root, result);
        return result;
    }

    private void inOrder(AVLNode node, ArrayList<Trabalhador> result) {
        if (node != null) {
            inOrder(node.left, result);
            result.add(node.trabalhador);
            inOrder(node.right, result);
        }
    }

    // Método para travessia em ordem inversa (decrescente)
    public ArrayList<Trabalhador> reverseOrder() {
        ArrayList<Trabalhador> result = new ArrayList<>();
        reverseOrder(root, result);
        return result;
    }

    private void reverseOrder(AVLNode node, ArrayList<Trabalhador> result) {
        if (node != null) {
            reverseOrder(node.right, result);
            result.add(node.trabalhador);
            reverseOrder(node.left, result);
        }
    }
    
        public void exibirOrdemAlfabeticaCrescente() {
        ArrayList<Trabalhador> trabalhadores = inOrder();
        for (Trabalhador trabalhador : trabalhadores) {
            System.out.println(trabalhador);
        }
    }

    public void exibirOrdemAlfabeticaDecrescente() {
        ArrayList<Trabalhador> trabalhadores = reverseOrder();
        for (Trabalhador trabalhador : trabalhadores) {
            System.out.println(trabalhador);
        }
    }


    
}



