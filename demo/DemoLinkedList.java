package demo;

import linkedlist.LinkedList;

public class DemoLinkedList {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();

        System.out.println("=== Testing LinkedList ===");
        System.out.println("Awalnya kosong? " + list.isEmpty());

        list.add("A");
        list.add("B");
        list.add("C");
        System.out.println("Setelah add A, B, C: " + list);
        System.out.println("Size: " + list.size());

        System.out.println("Mengandung 'B'? " + list.contains("B"));
        System.out.println("Mengandung 'Z'? " + list.contains("Z"));

        list.remove("B");
        System.out.println("Setelah remove 'B': " + list);
        System.out.println("Size akhir: " + list.size());
    }
}