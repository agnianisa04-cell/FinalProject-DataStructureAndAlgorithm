package tree;

/**
 * Implementasi Binary Search Tree (BST) untuk tipe data integer.
 */
public class BinarySearchTree {
    private static class Node {
        int key;
        Node left, right;

        Node(int key) {
            this.key = key;
        }
    }

    private Node root;

    /** Menyisipkan nilai baru ke dalam BST. Time Complexity: Avg O(log n), Worst O(n). */
    public void insert(int key) {
        root = insertRec(root, key);
    }

    private Node insertRec(Node node, int key) {
        if (node == null) return new Node(key);
        if (key < node.key) {
            node.left = insertRec(node.left, key);
        } else if (key > node.key) {
            node.right = insertRec(node.right, key);
        }
        return node;
    }

    /** Mencari keberadaan nilai di dalam BST. */
    public boolean search(int key) {
        return searchRec(root, key);
    }

    private boolean searchRec(Node node, int key) {
        if (node == null) return false;
        if (node.key == key) return true;
        return key < node.key ? searchRec(node.left, key) : searchRec(node.right, key);
    }

    /** Menampilkan isi BST secara inorder (terurut ascending). */
    public void printInorder() {
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(Node node) {
        if (node != null) {
            inorderRec(node.left);
            System.out.print(node.key + " ");
            inorderRec(node.right);
        }
    }
}