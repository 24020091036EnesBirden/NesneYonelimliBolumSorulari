package tr.edu.istiklal;

import java.util.ArrayList;

public class MyStack<E> extends ArrayList<E> {

    public boolean isEmpty(){
        return super.isEmpty();
    }
    public int getSize(){
        return size();
    }
    public E peek() {
        return get(size() - 1);
    }
    public void push(E o) {
        add(o);
    }
    @Override
    public String toString() {
        return "stack: " + super.toString();
    }
    public E pop() {
        if (isEmpty()) {
            return null;
        }
        E o = get(size() - 1);
        remove(size() - 1);
        return o;
    }
}
