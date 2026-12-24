package demo;

import queue.Queue;
import queue.EmptyQueueException; // Ganti ke QueueUnderflowException jika sudah di-rename

public class DemoQueue {
    public static void main(String[] args) {
        Queue<String> queue = new Queue<>();

        System.out.println("=== Testing Queue ===");
        queue.enqueue("Antrean 1");
        queue.enqueue("Antrean 2");
        queue.enqueue("Antrean 3");

        System.out.println("Peek paling depan: " + queue.peek());
        System.out.println("Size: " + queue.size());

        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("Apakah kosong sekarang? " + queue.isEmpty());

        // Edge case: dequeue dari queue kosong
        try {
            queue.dequeue();
        } catch (EmptyQueueException e) {
            System.out.println("Berhasil menangkap error: " + e.getMessage());
        }
    }
}