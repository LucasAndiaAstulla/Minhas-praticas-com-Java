package pckconsultorio;

public class AVLTree {
    private Node root;

    private class Node {
        Paciente paciente;
        Node left, right;
        int height;

        Node(Paciente paciente) {
            this.paciente = paciente;
            this.height = 1;
        }
    }

    // Funções auxiliares para a árvore AVL
    private int height(Node node) {
        return node == null ? 0 : node.height;
    }

    private int getBalance(Node node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }

    // Rotação à direita
    private Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;
        
        x.right = y;
        y.left = T2;
        
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        
        return x;
    }

    // Rotação à esquerda
    private Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;
        
        y.left = x;
        x.right = T2;
        
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        
        return y;
    }

    // Inserção de paciente
    public void insert(Paciente paciente) {
        root = insertNode(root, paciente);
    }

    private Node insertNode(Node node, Paciente paciente) {
        if (node == null) {
            return new Node(paciente);
        }

        int comparison = paciente.getNome().compareTo(node.paciente.getNome());
        
        if (comparison < 0) {
            node.left = insertNode(node.left, paciente);
        } else if (comparison > 0) {
            node.right = insertNode(node.right, paciente);
        } else {
            return node; // Paciente já existe
        }

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        if (balance > 1 && paciente.getNome().compareTo(node.left.paciente.getNome()) < 0) {
            return rightRotate(node);
        }

        if (balance < -1 && paciente.getNome().compareTo(node.right.paciente.getNome()) > 0) {
            return leftRotate(node);
        }

        if (balance > 1 && paciente.getNome().compareTo(node.left.paciente.getNome()) > 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        if (balance < -1 && paciente.getNome().compareTo(node.right.paciente.getNome()) < 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // Remoção de paciente da árvore
    public void remove(Paciente paciente) {
        root = removeNode(root, paciente);
    }

    private Node removeNode(Node root, Paciente paciente) {
        if (root == null) {
            return root;
        }

        int comparison = paciente.getNome().compareTo(root.paciente.getNome());

        if (comparison < 0) {
            root.left = removeNode(root.left, paciente);
        } else if (comparison > 0) {
            root.right = removeNode(root.right, paciente);
        } else {
            if (root.left == null || root.right == null) {
                Node temp = null;
                if (temp == root.left) {
                    temp = root.right;
                } else {
                    temp = root.left;
                }

                if (temp == null) {
                    temp = root;
                    root = null;
                } else {
                    root = temp;
                }
            } else {
                Node temp = minValueNode(root.right);
                root.paciente = temp.paciente;
                root.right = removeNode(root.right, temp.paciente);
            }
        }

        if (root == null) {
            return root;
        }

        root.height = 1 + Math.max(height(root.left), height(root.right));
        int balance = getBalance(root);

        if (balance > 1 && getBalance(root.left) >= 0) {
            return rightRotate(root);
        }

        if (balance > 1 && getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        if (balance < -1 && getBalance(root.right) <= 0) {
            return leftRotate(root);
        }

        if (balance < -1 && getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    private Node minValueNode(Node node) {
        Node current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    // Função de travessia em ordem
    public void inOrderTraversal(Node node, StringBuilder sb) {
        if (node != null) {
            inOrderTraversal(node.left, sb);
            sb.append(node.paciente).append("\n");
            inOrderTraversal(node.right, sb);
        }
    }

    public Node getRoot() {
        return root;
    }
}
