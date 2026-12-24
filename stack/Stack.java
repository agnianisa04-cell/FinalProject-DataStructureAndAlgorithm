package stack;

/**
 * Implementasi struktur data Stack (Last-In First-Out) generik.
 *
 * @param <T> Tipe data elemen dalam stack.
 */
public class Stack<T> {
    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data, Node<T> next) {
            this.data = data;
            this.next = next;
        }
    }

    private Node<T> top;
    private int size;

    public Stack() {
        this.top = null;
        this.size = 0;
    }

    /** Menambahkan elemen ke puncak stack. Time Complexity: O(1). */
    public void push(T item) {
        top = new Node<>(item, top);
        size++;
    }

    /** Menghapus dan mengembalikan elemen paling atas. Time Complexity: O(1). */
    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException("Stack is empty. Cannot pop.");
        }
        T item = top.data;
        top = top.next;
        size--;
        return item;
    }

    /** Melihat elemen paling atas tanpa menghapusnya. Time Complexity: O(1). */
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException("Stack is empty. Cannot peek.");
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }
}