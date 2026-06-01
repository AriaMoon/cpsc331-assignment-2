public class MyStack implements MyStackInterface{

    private MyLinkedList<T> stack;

    public MyStack(){
        this.stack = new MyLinkedList<>();
    }

}   /**
     * Add an element to the top of the stack. 
     */
    public void push(T value){
        stack.addFirst(value);
    }

    /**
     * Removes the element on the top of the stack and returns it. 
     * @return the element on top of the stack. 
     * @throws NoSuchElementException if the stack is empty. 
     */
    public T pop() throws NoSuchElementException{
        return stack.removeFirst();
    }

    /**
     * Returns the top element without removing it. 
     * @return the element on top of the stack. 
     * @throws NoSuchElementException if the stack is empty. 
     */
    public T peek() throws NoSuchElementException{
        stack.peekHead();
    }

    /**
     * @return true iff the stack is empty, false otherwise. 
     */
    public boolean isEmpty(){
        return stack.isEmpty();
    }

    /**
     * @return the number of elements in the stack. 
     */
    public int size(){
        return stack.size();
    }
}