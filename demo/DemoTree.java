package demo;

import tree.BinarySearchTree;

public class DemoTree {
    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();

        System.out.println("=== Testing BinarySearchTree ===");
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int v : values) {
            bst.insert(v);
        }

        System.out.print("Inorder traversal (terurut): ");
        bst.printInorder();

        System.out.println("Cari 40: " + bst.search(40));
        System.out.println("Cari 99: " + bst.search(99));
    }
}