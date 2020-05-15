import java.util.NoSuchElementException;

/**
 * @author Emmett Hannam
 * @version 12.10.19
 * 
 * @param <E>
 */
public class LinkedList<E> {
    private Node head;
    private int size;

    /**
     * Creates a new LinkedList with no head or size
     */
    public LinkedList() {
        head = null;
        size = 0;
    }
R
    /**
     * Creates a linklist from another one
     * @param linkList to set this linklist to
     */
    public LinkedList( LinkedList<E> linkList) { 
        head = linkList.head;
        size = linkList.size;
    }

    /**
     * adds obj to linklist
     * @param obj to be added
     * @return if it is added
     */
    public boolean add( E obj ) {
        addLast(obj);
        return true;
    }

    /**
     * add object add an index
     * @param index to add object
     * @param obj to be added
     */
    public void add( int index, E obj ) {
        if ( index < 0 || index > size ) {
            throw new IndexOutOfBoundsException();
        }
        if ( head == null ) {
            head = new Node(obj);
        }
        else if ( index == 0 ) {
            head = new Node(obj, head);
        }
        else {
            Node temp = head;
            for ( int i = 0; i < index - 1; i++ ) {
                temp = temp.next;
            }
            temp.next = new Node(obj, temp.next);
        }
        size++;
    }

    /**
     * add a linklist to the end this linkedlist
     * @param linkList to be added
     * @return if added
     */
    public boolean addAll( LinkedList<E> linkList ) {
        addAll( size, linkList );
        return true;
    }

    /**
     * add linklist at a specific index
     * @param index to be added at
     * @param linkList to be added
     * @return if added
     */
    public boolean addAll( int index, LinkedList<E> linkList ) {
        if ( index > size || index < 0 ) {
            throw new IndexOutOfBoundsException();
        }
        if ( head == null ) {
            head = linkList.head;
            size += linkList.size;
            return true;
        }
        else if ( index == 0 ) {
            Node temp2 = linkList.head;
            while ( temp2.next != null ) {
                temp2 = temp2.next;
            }
            temp2.next = head;
            head = linkList.head;
            size += linkList.size;
            return true;
        }
        else {
            Node temp = head;
            Node temp2 = linkList.head;
            while ( temp2.next != null ) {
                temp2 = temp2.next;
            }
            for ( int i = 0; i < index - 1; i++ ) {
                temp = temp.next;
            }
            temp2.next = temp.next;
            temp.next = linkList.head;
            size += linkList.size;
            return true;
        }
    }

    /**
     * add obj at front of linkedlist
     * @param obj to be added in the front
     */
    public void addFirst( E obj ) {
        add(0, obj);
    }

    /**
     * adds obj at end
     * @param obj to be added
     */
    public void addLast( E obj ) {
        add(size, obj);
    }

    /**
     * clears the linkedlist
     */
    public void clear() {
        head = null;
        size = 0;
    }

    /**
     * tests whether there is an obj in the linkedlist
     * @param obj to be tested if it is contained in the linkedlist
     * @return if the obj is in the linkedlist
     */
    public boolean contains( Object obj ) {
        return indexOf(obj) >= 0;
    }

    /**
     * gets first position
     * @return first obj
     */
    public E element() {
        if ( size == 0 ) {
            throw new NoSuchElementException();
        }
        return get(0);
    }

    /**
     * tests whether 
     * @param obj is object to be tested to
     * @return if equal to
     */
    @SuppressWarnings("unchecked")
    public boolean equals( Object obj ) {
        if ( obj instanceof LinkedList && size == ((LinkedList<E>)obj).size) {
            Node temp = head;
            Node temp2 = ((LinkedList<E>)obj).head;
            while ( temp != null ) {
                if ( !temp.data.equals(temp2.data) ) {
                    return false;
                }
                temp = temp.next;
                temp2 = temp2.next;
            }
            return true;
        }
        return false;
    }

    /**
     * 
     * @param index to 
     * @return object at that index
     */
    public E get( int index ) {
        if ( index < 0 || index > size ) {
            throw new IndexOutOfBoundsException();
        }
        if ( head == null ) {
            return null;
        }
        else {
            Node temp = head;
            for ( int i = 0; i < index; i++ ) {
                temp = temp.next;
            }
            return temp.data;
        }
    }

    /**
     * 
     * @return first element
     */
    public E getFirst() {
        return element();
    }

    /**
     * 
     * @return last element
     */
    public E getLast() {
        if (size == 0) {
            throw new NoSuchElementException();
        }
        else {
            return get(size - 1);
        }
    }

    /**
     * 
     * @param obj to find
     * @return index of obj
     */
    public int indexOf( Object obj ) {
        Node temp = head;
        for ( int i = 0; i < size; i++ ) {
            if (temp.data.equals(obj)) {
                return i;
            }
            temp = temp.next;
        }
        return -1;
    }

    /**
     * 
     * @return if empty
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * 
     * @param obj to find last index of
     * @return index
     */
    public int lastIndexOf( Object obj ) {
        int i = -1;
        if ( contains(obj) ) {
            Node temp = head;
            for ( int j = 0; j < size; j++ ) {
                if ( get(j).equals(obj)) {
                    i = j;
                }
                temp = temp.next;
            }
        }
        return i;
    }

    /**
     * 
     * @param obj to be added 
     * @return if added
     */
    public boolean offer( E obj ) {
        return add(obj);
    }

    /**
     * 
     * @param obj to be added first
     * @return if added first 
     */
    public boolean offerFirst( E obj ) {
        add(0, obj);
        return true;
    }

    /**
     * 
     * @param obj to be added last
     * @return if added last
     */
    public boolean offerLast( E obj ) {
        return add(obj);
    }

    /**
     * 
     * @return first element
     */
    public E peek() {
        if ( size == 0 ) {
            return null;
        }
        return head.data;
    }

    /**
     * 
     * @return first element
     */
    public E peekFirst() {
        if ( size == 0 ) {
            return null;
        }
        return head.data;
    }

    /**
     * 
     * @return last element
     */
    public E peekLast() {
        if ( size == 0 ) {
            return null;
        }
        return getLast();
    }

    /**
     * removes head
     * @return first element
     */
    public E poll() {
        if ( size == 0 ) {
            return null;
        }
        return remove(0);
    }

    /**
     * 
     * @return first element
     */
    public E pollFirst() {
        return poll();
    }

    /**
     * 
     * @return last element
     */
    public E pollLast() {
        if ( size == 0 ) {
            return null;
        }
        return remove(size - 1);
    }

    /**
     * 
     * @return element in end
     */
    public E pop() {
        return removeFirst();
    }

    /**
     * 
     * @param obj to be added 
     */
    public void push( E obj ) {
        addFirst(obj);
    } 

    /**
     * removes head
     * @return first element
     */
    public E remove() {
        if ( size == 0 ) {
            throw new NoSuchElementException();
        }
        return remove(0);
    }

    /**
     * 
     * @param index is position to be removed
     * @return element at index
     */
    public E remove( int index ) {
        if ( index < 0 || index >= size ) {
            throw new IndexOutOfBoundsException();
        }
        Node temp = head;
        if ( index == 0 ) {
            head = head.next;
            size--;
            return temp.data;
        }
        else {
            Node temp2 = head;
            temp = temp.next;
            for ( int i = 0; i < index - 1; i++ ) {
                temp2 = temp2.next;
                temp = temp.next;
            }
            temp2.next = temp2.next.next;
            size--;
            return temp.data;
        }
    }

    /**
     * 
     * @param obj to be removed
     * @return if removed
     */
    public boolean remove( Object obj ) {
        if ( contains(obj) ) {
            remove(indexOf(obj));
            return true;
        }
        return false;
    }

    /**
     * 
     * @return first element that is removed
     */
    public E removeFirst() {
        if ( size == 0 ) {
            throw new NoSuchElementException();
        }
        return remove();
    }

    /**
     * 
     * @return last element that is removed
     */
    public E removeLast() {
        if ( size == 0 ) {
            throw new NoSuchElementException();
        }
        return remove(size - 1);
    }

    /**
     * 
     * @param linkList to removed similar elements
     * @return is any change has occurred
     */
    public boolean removeAll( LinkedList<E> linkList ) {
        boolean removed = false;
        if ( head == null ) {
            return removed;
        }
        else {
            for ( int i = 0; i < linkList.size; i++ ) {
                while ( indexOf(linkList.get(i)) != -1) {
                    remove(linkList.get(i));
                }
            }
        }
        return removed;
    }

    /**
     * 
     * @param index to change
     * @param obj to change index position with
     * @return changed obj
     */
    public E set(int index, E obj ) {
        if ( index < 0 || index >= size ) {
            throw new IndexOutOfBoundsException();
        }
        else {
            Node temp = head;
            for ( int i = 0; i < index; i++ ) {
                temp = temp.next;
            }
            E datum = temp.data;
            temp.data = obj;
            return datum;
        }
    }

    /**
     * 
     * @return size of linked list
     */
    public int size() {
        return size;
    }

    /**
     * 
     * @return linked list in string
     */
    public String toString() {
        Node temp = head;
        String hold = "[";
        if ( temp != null ) {
            hold += temp.data;
            temp = temp.next;
        }
        while ( temp != null ) {
            hold += ", " + temp.data;
            temp = temp.next;
        }
        return hold + "]";
    }

    /**
     * 
     * @param fIndex is first position to be included
     * @param lIndex is last index to not be included
     * @return sublist  from findex to lindex
     */
    public LinkedList<E> subList(int fIndex, int lIndex) {
        if ( fIndex < 0 || lIndex > size ) {
            throw new IndexOutOfBoundsException();
        }
        else if ( fIndex > lIndex ) {
            throw new IllegalArgumentException();
        }
        else if (fIndex == lIndex) {
            return new LinkedList<E>();
        }
        else {
            LinkedList<E> lList = new LinkedList<>();
            for ( int i = fIndex; i < lIndex; i++ ) {
                lList.add(get(i));
            }
            return lList;
        }
    }

    /**
     * 
     * @return linkedlist as array
     */
    public Object[] toArray() {
        Object[] oRray = new Object[size];
        for ( int i = 0; i < size; i++ ) {
            oRray[i] = get(i);
        }
        return oRray;
    }

    /**
     * 
     * @author darrenhannam
     * @version 11.17.19
     * 
     */
    private class Node {

        private E data;
        private Node next;

        /**
         * 
         * @param data to put into new node
         */
        public Node( E data ) {
            this.data = data;
            this.next = null;
        }

        /**
         * 
         * @param data to put into new node
         * @param next node
         */
        public Node( E data, Node next ) {
            this.data = data;
            this.next = next;
        }

    }
}
