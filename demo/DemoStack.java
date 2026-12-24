package demo;

import stack.Stack;
import stack.EmptyStackException; // Ganti ke StackUnderflowException jika sudah di-rename

public class DemoStack {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        System.out.println("=== Testing Stack ===");
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Peek elemen teratas: " + stack.peek());
        System.out.println("Size: " + stack.size());

        System.out.println("Pop: " + stack.pop());
        System.out.println("Pop: " + stack.pop());
        System.out.println("Pop: " + stack.pop());
        System.out.println("Apakah kosong sekarang? " + stack.isEmpty());

        // Edge case: pop dari stack kosong
        try {
            stack.pop();
        } catch (EmptyStackException e) {
            System.out.println("Berhasil menangkap error: " + e.getMessage());
        }
    }
}