package queue;

/**
 * Implementasi struktur data Queue (First-In First-Out) generik.
 *
 * @param <T> Tipe data elemen dalam queue.
 */
public class Queue<T> {
    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> front;
    private Node<T> rear;
    private int size;

    public Queue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    /** Menambahkan elemen ke bagian belakang antrean. Time Complexity: O(1). */
    public void enqueue(T item) {
        Node<T> newNode = new Node<>(item);
        if (isEmpty()) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    /** Menghapus dan mengembalikan elemen paling depan. Time Complexity: O(1). */
    public T dequeue() {
        if (isEmpty()) {
            throw new EmptyQueueException("Queue is empty. Cannot dequeue.");
        }
        T item = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return item;
    }

    /** Melihat elemen paling depan tanpa menghapusnya. Time Complexity: O(1). */
    public T peek() {
        if (isEmpty()) {
            throw new EmptyQueueException("Queue is empty. Cannot peek.");
        }
        return front.data;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return size;
    }
}