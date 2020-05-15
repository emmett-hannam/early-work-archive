
/**
 * 
 * @author Emmett Hannam
 * @version 10/24/2019
 *  This is an my Generic ArrayList
 *  @param <E> object type
 */
public class MyArrayList<E> {

    private int size;
    private Object[] list;

    /**
     * 
     * Automatically sets size to 0 and initializes the array with a size of 8.
     */
    public MyArrayList() {
        this(8);
    }

    /**
     * sets array to specific size
     * @param cap size to set the array to
     */
    public MyArrayList(int cap) {
        if (cap < 0) {
            throw new NegativeArraySizeException();
        }
        else {
            size = 0;
            list = new Object[cap];
        }
    }

    /**
     * set arraylist to premade one
     * @param mAL is a premade arraylist to set the classes to
     */
    public MyArrayList(MyArrayList<E> mAL) {
        size = mAL.size();
        list = new Object[size];
        for ( int a = 0; a < size; a++ ) {
            list[a] = mAL.get(a);
        }
    }

    /**
     * add string
     * @param obj adds a string to the array
     * @return boolean if it was added
     */
    public boolean add(Object obj) {
        if ( size >= list.length ) {
            sizeIncrease();
        }
        list[size] = obj;
        size++;
        return true;
    }

    /**
     * -1 for size
     * add string at index
     * @param index is place to be added in array
     * @param obj is string to be added
     */
    public void add(int index, Object obj) {
        if ( index > size || index < 0 ) {
            throw new IndexOutOfBoundsException();
        }
        if ( size + 1 >= list.length ) {
            sizeIncrease();
        }
        for ( int a = size; a > index; a-- ) {
            list[a] = list[ a - 1 ];
        }
        list[index] = obj;
        size++;
    }

    /**
     * add an array
     * @param array to add to current array
     * @return boolean if added
     */
    public boolean addAll(MyArrayList<E> array) {
        Object[] temp = new Object[array.size() + list.length];
        for ( int a = 0; a < size; a++ ) {
            temp[a] = list[a];
        }
        for ( int a = 0; a < array.size(); a++ ) {
            temp[a + size] = array.get(a);
        }
        list = temp;
        size += array.size();
        return true;
    }

    /**FINISH THIS
     * add array at index
     * @param index starting at
     * @param array to be added 
     * @return boolean if added 
     */
    public boolean addAll(int index, MyArrayList<E> array) {
        if ( index > size || index < 0 ) {
            throw new IndexOutOfBoundsException();
        }
        MyArrayList<E> temp = new MyArrayList<E>(array.size() + size);
        temp.addAll(subList(0, index));
        temp.addAll(array);
        temp.addAll(subList(index, size));
        for ( int a = 0; a < temp.size(); a++ ) {
            list[a] = temp.get(a);
        }
        return true;
    }

    /**
     * empty array
     */
    public void clear() {
        list = new Object[list.length];
        size = 0;
    }

    /**
     * sees if string is in array
     * @param obj that may or may not be in array
     * @return boolean if word is in array
     */
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /**
     * kajiger
     * @param obj aList to compare
     * @return boolean if they're "equal"
     */
    public boolean equals(Object obj) {
        if (obj instanceof MyArrayList ) {
            @SuppressWarnings("rawtypes")
            MyArrayList tList = (MyArrayList)obj;
            if (tList.size() != size) {
                return false;
            }
            for ( int a = 0; a < size; a++ ) {
                if ( ! list[a].equals(tList.get(a)) ) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    /**
     * gets string at index
     * @param index that string to get is at
     * @return string at index
     */
    public Object get(int index) {
        if ( index >= size || index < 0 ) {
            throw new IndexOutOfBoundsException();
        }
        return list[index];
    }

    /**
     * finds string in array
     * @param obj to find
     * @return int -1 if string not in array or index of string in array
     */
    public int indexOf(Object obj) {
        for ( int i = 0; i < size; i++ ) {
            if ( list[i].equals(obj) ) {
                return i;
            }
        }
        return -1;
    }

    /**
     * is array empty
     * @return boolean True if the ArrayList is empty. False if it is not
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * finds last spot in array f string
     * @param obj is string to find
     * @return int the position of the last occurrence of the string
     */
    public int lastIndexOf(Object obj) {
        for ( int i = size - 1; i >= 0; i-- ) {
            if ( list[i].equals(obj) ) {
                return i;
            }
        }
        return -1;
    }

    /**
     * tyirytityty
     * @param index is the location of the string being removed
     * @return string that was removed
     */
    public Object remove(int index) {
        if ( index >= size || index < 0 ) {
            throw new IndexOutOfBoundsException();
        }
        Object temp = list[index];
        for (int i = index; i < size; i++ ) {
            list[i] = list[i + 1];
        }
        --size;
        return temp;
    }

    /**
     * removes first instance of word
     * @param obj to remove
     * @return boolean if it is removed
     */
    public boolean remove(Object obj) {
        if ( contains(obj) ) {
            remove(indexOf(obj));
            return true;
        }
        return false;
    }

    /**
     * removes all the values in the param array from the current array list
     * @param array with values to be removed
     * @return boolean if the values have been removed
     */
    public boolean removeAll(MyArrayList<E> array) {
        boolean removed = false;
        for ( int i = 0; i < array.size(); i++ ) {
            if ( contains(array.get(i)) ) {
                remove(indexOf(array.get(i)));
                removed = true;
                i--;
            }
        }
        return removed;
    }

    /** 
     * Sets string at index to word
     * @param index of position to replace value
     * @param obj is string to replace at index
     * @return Object replaced string
     */
    public Object set(int index, Object obj) {
        if ( index >= size || index < 0 ) {
            throw new IndexOutOfBoundsException();
        }
        Object rObj = list[index];
        list[index] = obj;
        return rObj;
    }

    /**
     * returns length of array
     * @return int size of list
     */
    public int size() {
        return size;
    }

    /**
     * Returns arrayList of range of values in array
     * @param fIndex that is going to added to the returned array
     * @param lIndex is the exclusive last index of the added array
     * @return MyArrayList an array of values from the main array
     */
    public MyArrayList<E> subList(int fIndex, int lIndex) {
        if ( lIndex <= fIndex ) {
            throw new IndexOutOfBoundsException();
        }
        if ( fIndex >= size || fIndex < 0 ) {
            throw new IndexOutOfBoundsException();
        }
        if ( lIndex > size ) {
            throw new IndexOutOfBoundsException();
        }
        MyArrayList<E> nList = new MyArrayList<E>(lIndex - fIndex);
        for (int i = fIndex; i < lIndex; i++ ) {
            nList.add(list[i]);
        }
        return nList;
    }

    /**
     * turns arraylist to an array
     * @return Object[] arraylist as a string array
     */
    public Object[] toArray() {
        Object[] temp = new Object[size];
        for (int i  = 0; i < size; i++) {
            temp[i] = list[i];
        }
        return temp;
    }

    /**
     * trim array size to limit with values
     */
    public void trimToSize() {
        Object[] temp = new Object[size];      
        for (int i = 0; i < size; i++) {
            temp[i] = list[i];
        }
        list = temp;

        //list = Arrays.copyOf(list, size);
    }

    /**
     * @return string array as string
     */
    public String toString() {
        if ( size == 0 ) {
            return "[]";
        }
        String hold = "[" + list[0];
        for ( int i = 1; i < size; i++ ) {
            hold += ", " + list[i];
        }
        return hold + "]";
    }

    /**
     * Increase the size of the array for other methods
     */
    private void sizeIncrease() {
        if ( list.length == 0 ) {
            list = new String[2];
        }
        else {
            Object[] temp = new Object[list.length * 2];
            for ( int a = 0; a < list.length; a++ ) {
                temp[a] = list[a];

            }
            list = temp;
        }
    }

}
