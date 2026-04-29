package main.java;

public class BinaryTree<E extends Comparable<E>> {
    private Node root;

    private class Node {
        E data;
        Node left, right;

        Node(E data) {
            this.data = data;
            left = right = null;
        }
    }

    // Método para insertar un elemento
    public void insert(E data) {
        root = insertRec(root, data);
    }

    private Node insertRec(Node root, E data) {
        if (root == null) {
            root = new Node(data);
            return root;
        }
        if (data.compareTo(root.data) < 0) {
            root.left = insertRec(root.left, data);
        } else if (data.compareTo(root.data) > 0) {
            root.right = insertRec(root.right, data);
        }
        return root;
    }

    // Método para buscar un elemento
    public E search(E data) {
        Node result = searchRec(root, data);
        return result != null ? result.data : null;
    }

    private Node searchRec(Node root, E data) {
        if (root == null || root.data.compareTo(data) == 0) {
            return root;
        }
        if (root.data.compareTo(data) > 0) {
            return searchRec(root.left, data);
        }
        return searchRec(root.right, data);
    }

    // Recorrido In-order
    public void inOrder() {
        inOrderRec(root);
        System.out.println();
    }

    private void inOrderRec(Node root) {
        if (root != null) {
            inOrderRec(root.left);
            System.out.print(root.data + " ");
            inOrderRec(root.right);
        }
    }
}
