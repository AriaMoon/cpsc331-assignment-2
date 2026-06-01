import java.util.NoSuchElementException;

/**
 * This is the interface for your MyStack<T> class. You should implement all the methods in this interface using the MyLinkedList<T> class provided to you.
 * 
 * You may NOT change the method signatures in this interface. You may add private helper methods to your MyStack<T> class if you wish, but it should not be necessary.
 * 
 * Reminder: Implementation must ensure all ops are Theta(1) time.
 */

public interface MyStackInterface<T> {

    /**
     * Add an element to the top of the stack. 
     */
    public void push(T value);

    /**
     * Removes the element on the top of the stack and returns it. 
     * @return the element on top of the stack. 
     * @throws NoSuchElementException if the stack is empty. 
     */
    public T pop() throws NoSuchElementException;

    /**
     * Returns the top element without removing it. 
     * @return the element on top of the stack. 
     * @throws NoSuchElementException if the stack is empty. 
     */
    public T peek() throws NoSuchElementException;

    /**
     * @return true iff the stack is empty, false otherwise. 
     */
    public boolean isEmpty();

    /**
     * @return the number of elements in the stack. 
     */
    public int size();
}



