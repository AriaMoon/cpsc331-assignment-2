public class MyQueue implements MyQueueInterface{

    private MyLinkedList<T> linkedQueue;

    public MyQueue(){
        this.linkedQueue = new MyLinkedList<>();
    }

    //modify tp take integers as per the assignment??
    @Override
    public void enqueue(T value){
        //basically, add to the end, uodate tail (head if empty)
        linkedQueue.addLast(value);
    }
    
    /**
     * Removes and returns the element at the front of the queue.
     * @return the element at the front of the queue.   
     * @throws NoSuchElementException if the queue is empty.
     */
    @Override
    public T dequeue() throws NoSuchElementException{
        return linkedQueue.removeFirst();
    }

    /**
     * Returns the front element without removing it.
     * @return the element at front of the queue.
     * @throws NoSuchElementException if the queue is empty.
     */
    @Override
    public T front() throws NoSuchElementException{
        return linkedQueue.peekHead();
    }

    /**
     * @return true iff the queue is empty. False otherwise.
     */
    @Override
    public boolean isEmpty(){
        return linkedQueue.isEmpty();
    }

    /**
     * @return the number of elements in the queue. 
     */
    @Override
    public int size();{
        return linkedQueue.size();//call this method on an initialized instance
    }
}