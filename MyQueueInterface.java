import java.util.NoSuchElementException;

/**
 * This is the interface for your MyQueue<T> class. You  should implement all the methods in this interface using the MyLinkedList<T> class provided to you.
 * 
 * You may NOT change the method signatures in this interface. You may add private helper methods to your MyQueue<T> class if you wish, but it should not be necessary. 
 * 
 * Reminder: Implementation must ensure all ops are Theta(1) time.
 */

public interface MyQueueInterface<T> {
    
    /**
     * Add an element to the back of the queue. 
     */
    public void enqueue(T value);

    /**
     * Removes and returns the element at the front of the queue.
     * @return the element at the front of the queue.   
     * @throws NoSuchElementException if the queue is empty.
     */
    public T dequeue() throws NoSuchElementException;

    /**
     * Returns the front element without removing it.
     * @return the element at front of the queue.
     * @throws NoSuchElementException if the queue is empty.
     */
    public T front() throws NoSuchElementException;

    /**
     * @return true iff the queue is empty. False otherwise.
     */
    public boolean isEmpty();

    /**
     * @return the number of elements in the queue. 
     */
    public int size();
}
