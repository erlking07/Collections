import java.util.NoSuchElementException;
import java.util.LinkedList;
import java.util.Set;

/**
 * Write a description of class MyLinkedList here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MyRobustLinkedList <E extends Comparable<E>> extends MyLinkedList<E> {
    
    
    /**
     * Adds element at end of list.
     * @param element The element that is added to the back
     */
    public void add(E element) {
        Node newNode = new Node(element);
        if(tail != null) {
            tail.setNext(newNode);
        }else {
            head = newNode;
        }
        tail = newNode;
        size++;
    }
    
    public void add(int index, E element) {
        Node hold = head;
        Node newNode = new Node(element);
        if(index>=0 && index <=size) {
            if(index == size) {
                add(element);
            }else if(index != 0) {
                for(int i = 0; i < index-1; i++) {
                    hold = hold.getNext();
                }
                Node holdPointer = hold.getNext();
                hold.setNext(newNode);
                newNode.setNext(holdPointer);
                size++;
            } else {
                addHead(element);
            }
        }else {
            throw new IndexOutOfBoundsException();
        }
    }
    
    public E get(int index) {
        if(index>=0 && index <size) {
            Node hold = head;
            for(int i = 0; i < index; i++) {
                    hold = hold.getNext();
            }
            return (E) hold.getElement();
        } else {
            throw new IndexOutOfBoundsException();
        }
    }
    
    public void set(int index, E element) {
        if(index>=0 && index <size) {
            Node hold = head;
            Node newNode = new Node(element);
                for(int i = 0; i < index; i++) {
                    hold = hold.getNext();
                }
                hold.setElement(element);
        }else{
            throw new IndexOutOfBoundsException();
        }
    }
    
    public E remove(int index) {
        Node hold = head;
         if(index >= 0 && index < size) {
            if(index != 0) {
                for(int i = 0; i < index-1; i++) {
                    hold = hold.getNext();
                }
                Node removedNode = hold.getNext();
                hold.setNext(removedNode.getNext());
                size--;
                if(index == size) {
                    tail = hold;
                }
                return (E) (removedNode.getElement());
            }else{
                return removeHead();
            }
        }else {
            throw new IndexOutOfBoundsException();
        }
    }
    
    /**
     * Removes and returns element at beginning of list.
     * @return element The element that is removed from the front
     */
    public E removeHead() {
        if(isEmpty()) {
            throw new NoSuchElementException("Linked List is Empty.");
        }
        if(size == 1) {
            tail = null;
        }
        E element = (E)head.getElement();
        head = head.getNext();
        size--;
        return element;
    }
    
    /**
     * Returns element at beginning of list.
     * @return element The element that in the front
     */
    public E getHead() {
        if(isEmpty()) {
            throw new NoSuchElementException("Linked List is Empty."); 
        }
        return (E) head.getElement();
    }
    
    /**
     *  Indicates whether list is empty.
     * @return True if is empty otherwise false
     */
    public boolean isEmpty() {
        return head == null;
    }
    
    /**
     *  Returns number of elements in list.
     * @return number of elements in list
     */
    public int size() {
        return size;
    }
    
    /**
     * Returns elements in list as one string.
     * @return elements in list as one string in order
     */
    public String toString() {
        Node point = head;
        String str = "";
        if(head != null) {
            while(point.getNext() != null)
            {
                str = str + point.getElement() + ", ";
                point = point.getNext();
            }
            str = str + point.getElement();
        }
        return str;
    }
    
    public int indexOf(E element) {
        Node point = head;
        for(int i = 0; i < size();i++) {
            if(element == null) {
                if (point.getElement() == null) {
                    return i;
                }
                }else if(element.equals(point.getElement())) {
                    return i;
                }
                point = point.getNext();
        }
        return -1;
        }
        
    public int lastIndexOf(E element) {
         Node point = head;
        int store = -1;
        for(int i = 0; i < size();i++) {
            if(element == null) {
                if (point.getElement() == null) {
                    store = i;
                }
                }else if(element.equals(point.getElement())) {
                    store = i;
                }
                point = point.getNext();
        }
        return store;
        }
        
    public boolean remove(E element) {
       int index = indexOf(element);
        if(index == -1) {
            return false;
            } else {
            remove(index);
            return true;
            }
    }
    
    public void insertSorted(E element) {
        Node point = head;
        if(element == null) {
            add(element);
        }
        for(int i = 0; i < size();i++) {
            if(point.getElement() != null) {
                if(element.compareTo((E)point.getElement()) < 0) {
                    add(i,element);
                    return;
                }
                point = point.getNext();
            }
        }
        add(size,element);
    }
       
}
