import java.util.NoSuchElementException;

/**
 * This is a generic singly linked list implementation that you will use to implement your MyStack<T> and MyQueue<T> classes.
 * 
 * This class is provided for you and you SHOULD NOT modify it. 
 * 
 * It supports O(1) insertion and deletion at the head, and O(1) insertion at the tail. This enables you to implement all ADT methods in Theta(1) time. 
 * 
 * 
 */
public class MyLinkedList<T> {

    //Node class representing one element in a list. 
    static class Node<T> {
        T value;
        Node<T> next;

        Node(T value) {
            this.value = value;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    //Constructor to create an empty list. 
    public MyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    //@return true iff the list is empty
    public boolean isEmpty() {
        return size == 0;
    }

    //@return number of elements in list
    public int size() {
        return size;
    }

    //@return value at head without removing it. 
    public T peekHead() {
        if(isEmpty()) {
            throw new NoSuchElementException("List is empty");
        }
        return head.value;
    }

    //Insert value at the front of the list
    public void addFirst(T value) {
        Node<T> n = new Node<>(value);
        n.next = head;
        head = n;
        if(tail == null) {
            tail = n;
        }
        size++;
    }

    //Insert value at the back of the list
    public void addLast(T value) {
        Node<T> n = new Node<>(value);
        if(tail ==null) {
            head = n;
            tail = n;
        } else {
            tail.next = n;
            tail = n;
        }
        size++;
    }

    //Removes and returns the value at the front of the list. 
    public T removeFirst() {
        if(isEmpty()) {
            throw new NoSuchElementException("List is empty");
        }
        T value = head.value;
        head = head.next;
        size--;
        if(size == 0) {
            tail = null;
        }
        return value;
    }

    //Simple string representation of the list, you can use for debugging. 
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node<T> current = head;
        sb.append('[');
        while(current != null) {
            sb.append(current.value);
            if(current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append(']');
        return sb.toString();
    }


}