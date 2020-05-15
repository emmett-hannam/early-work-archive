import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.NoSuchElementException;

import org.junit.Test;
import org.junit.Before;
import org.junit.After;

/**
 * 
 * @author Emmett Hannam
 * @version 11/26/2019
 */
public class LinkedListTest {
    
    LinkedList<String> words;
    LinkedList<String> words2;
    LinkedList<String> words3;
    
    /**
     * 
     */
    @Before
    public void setUp() {
        words = new LinkedList<String>();
        words.add("Dog");
        words.add("Cat");
        words.add("Lizard");
        words2 = new LinkedList<String>();
        words2.add("Apple");
        words2.add("Orange");
        words2.add("Banana");
        words3 = new LinkedList<String>();
    }
    
    /**
     * 
     */
    @After
    public void tearDown() {
        words.clear();
        words2.clear();
        words3.clear();
    }
    
    /**
     * 
     */
    @Test
    public void testConstructor1() {
        words3 = new LinkedList<String>();
        assertEquals(0, words3.size() );
    }
    
    /**
     * 
     */
    @Test
    public void testConstructor2() {
        words3 = new LinkedList<String>(words);
        assertEquals(3, words3.size() );
    }
    
    /**
     * 
     */
    @Test
    public void testAdd1() {
        assertEquals(null, words3.get(0));
        words3.add("Dogs");
        assertEquals("Dogs", words3.get(0));
        words3.add("Cats");
        assertEquals("Cats", words3.get(1));
    }
    
    /**
     * 
     */
    @Test (expected = IndexOutOfBoundsException.class)
    public void testAdd2() {
        assertEquals("Dog", words.get(0));
        words.add(0, "Chimps");
        assertEquals("Chimps", words.get(0));
        words.add(-1, "Error");
    }
    
    /**
     * 
     */
    @Test (expected = IndexOutOfBoundsException.class)
    public void testAdd3() {
        assertEquals("Dog", words.get(0));
        words.add(0, "Chimps");
        assertEquals("Chimps", words.get(0));
        words.add(10, "Error");
    }
    
    /**
     * 
     */
    @Test
    public void testAddAll1() {
        words.addAll(words2);
        assertEquals("Apple", words.get(3));
    }
    
    /**
     * 
     */
    @Test (expected = IndexOutOfBoundsException.class)
    public void testAddAll2() {
        words.addAll(0, words2);
        assertEquals("Apple", words.get(0));
        words3.addAll(0,words);
        assertEquals("Dog", words.get(3));
        words.addAll(-1, words3);
    }
    
    /**
     * 
     */
    @Test (expected = IndexOutOfBoundsException.class)
    public void testAddAll3() {
        words.addAll(0, words2);
        assertEquals("Apple", words.get(0));
        words3.addAll(0,words);
        assertEquals("Dog", words.get(3));
        words.addAll(10, words3);
    }
    
    /**
     * 
     */
    @Test
    public void testAddFirst() {
        words.addFirst("Frog");
        assertEquals("Frog", words.get(0));
    }
    
    /**
     * 
     */
    @Test
    public void testAddLast() {
        words.addLast("Frog");
        assertEquals("Frog", words.get(words.size()-1));
    }
    
    /**
     * 
     */
    @Test
    public void testClear() {
        assertEquals("Dog", words.get(0));
        words.clear();
        assertNull(words.get(0));
    }
    
    /**
     * 
     */
    @Test
    public void testContains() {
        assertTrue(words.contains("Dog"));
        assertFalse(words.contains("Human"));
        assertTrue(words.contains("Lizard"));
    }
    
    /**
     * 
     */
    @Test
    public void testElement() {
        assertEquals("Dog", words.element());
    }
    
    /**
     * 
     */
    @Test
    public void testEquals() {
        assertFalse(words.equals(words2));
        words3 = words;
        assertTrue(words.equals(words3));
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(1);
        nums.add(2);
        nums.add(3);
        nums.add(4);
        nums.add(5);
        nums.add(6);
        assertFalse(words.equals(nums));
        LinkedList<Integer> nums2 = new LinkedList<>();
        assertFalse(words.equals(nums2));
        nums2.add(4);
        nums2.add(5);
        nums2.add(6);
        assertFalse(words.equals(nums2));
    }
    
    /**
     * 
     */
    @Test (expected = IndexOutOfBoundsException.class)
    public void testGet() {
        assertEquals("Dog", words.get(0));
        assertEquals("Cat", words.get(1));
        assertEquals("Lizard", words.get(2));
        words.get(-1);
    }
    
    /**
     * 
     */
    @Test (expected = IndexOutOfBoundsException.class)
    public void testGet2() {
        assertEquals("Dog", words.get(0));
        assertEquals("Cat", words.get(1));
        assertEquals("Lizard", words.get(2));
        words.get(10);
    }
    
    /**
     * 
     */
    @Test
    public void testGetFirst() {
        assertEquals("Apple", words2.getFirst());
        assertEquals("Dog", words.getFirst());
    }
    
    /**
     * 
     */
    @Test
    public void testGetLast() {
        assertEquals("Banana", words2.getLast());
        assertEquals("Lizard", words.getLast());
        assertNull(words3.getLast());
    }
    
    /**
     * 
     */
    @Test
    public void testIndexOf() {
        assertEquals(0, words.indexOf("Dog"));
        assertEquals(1, words.indexOf("Cat"));
        assertEquals(2, words.indexOf("Lizard"));
        assertEquals(-1, words.indexOf("Human"));
    }
    
    /**
     * 
     */
    @Test
    public void testLastIndexOf() {
        words.add("Dog");
        assertEquals(3, words.lastIndexOf("Dog"));
        assertEquals(-1, words.lastIndexOf("House"));
    }
    
    /**
     * 
     */
    @Test
    public void testIsEmpty() {
        assertTrue(words3.isEmpty());
        assertFalse(words.isEmpty());
        assertFalse(words2.isEmpty());
    }
    
    /**
     * 
     */
    @Test
    public void testOffer() {
        words.offer("Fish");
        assertEquals("Fish", words.get(words.size() - 1));
    }
    
    /**
     * 
     */
    @Test
    public void testOfferFirst() {
        words.offerFirst("Fish");
        assertEquals("Fish", words.get(0));
    }
    
    /**
     * 
     */
    @Test
    public void testOfferLast() {
        words.offerLast("Fish");
        assertEquals("Fish", words.get(words.size() - 1));
    }
    
    /**
     * 
     */
    @Test
    public void testPeek() {
        assertEquals("Dog", words.peek());
        assertEquals("Apple", words2.peek());
    }
    
    /**
     * 
     */
    @Test
    public void testPeekFirst() {
        assertEquals("Dog", words.peekFirst());
        assertEquals("Apple", words2.peekFirst());
    }
    
    /**
     * 
     */
    @Test
    public void testPeekLast() {
        assertEquals("Lizard", words.peekLast());
        assertEquals("Banana", words2.peekLast());
    }
    
    /**
     * 
     */
    @Test
    public void testPoll() {
        assertEquals(3, words.size());
        assertEquals("Dog", words.poll());
        assertEquals(2, words.size());
    }
    
    /**
     * 
     */
    @Test
    public void testPollFirst() {
        assertEquals(3, words.size());
        assertEquals("Dog", words.pollFirst());
        assertEquals(2, words.size());
    }
    
    /**
     * 
     */
    @Test
    public void testPollLast() {
        assertEquals(3, words.size());
        assertEquals("Lizard", words.pollLast());
        assertEquals(2, words.size());
    }
    
    /**
     * 
     */
    @Test (expected = NoSuchElementException.class )
    public void testPop() {
        assertEquals(3, words.size());
        assertEquals("Lizard", words.pop());
        assertEquals(2, words.size());
        assertEquals("Cat", words.pop());
        assertEquals(1, words.size());
        assertEquals("Dog", words.pop());
        assertEquals(0, words.size());
        words3.pop();
    }
    
    /**
     * 
     */
    @Test
    public void testPush() {
        assertEquals("Lizard", words.get(words.size() - 1));
        words.push("Fish");
        words.push("Frog");
        assertEquals("Fish", words.get(3));
        assertEquals("Frog", words.get(4));
    }
    
    /**
     * 
     */
    @Test (expected = NoSuchElementException.class)
    public void testRemove1() {
        assertEquals(3, words.size());
        assertEquals("Dog", words.remove());
        assertEquals(2, words.size());
        assertNull(words3.remove());
    }
    
    /**
     * 
     */
    @Test (expected = IndexOutOfBoundsException.class)
    public void testRemove2() {
        assertEquals("Cat", words.remove(1));
        assertEquals("Lizard", words.remove(1));
        words.remove(-1);
    }
    
    /**
     * 
     */
    @Test (expected = IndexOutOfBoundsException.class)
    public void testRemove3() {
        assertEquals("Cat", words.remove(1));
        assertEquals("Lizard", words.remove(1));
        words.remove(10);
    }
    
    /**
     * 
     */
    @Test
    public void testRemoveAll() {
        words.addAll(words2);
        words.add("Dog");
        words3.add("Dog");
        words3.add("Cat");
        words3.add("Apple");
        assertEquals(7, words.size());
        assertTrue(words.removeAll(words3));
        assertEquals(3, words.size());
        assertFalse(words.removeAll(words3));
        words3.clear();
        assertFalse(words3.removeAll(words));
        assertFalse(words.removeAll(words3));
    }
    
    /**
     * 
     */
    @Test
    public void testRemoveFirst() {
        assertEquals("Dog", words.removeFirst());
        assertEquals("Cat", words.get(0));
    }
    
    /**
     * 
     */
    @Test
    public void testRemoveLast() {
        assertEquals("Lizard", words.removeLast());
        assertEquals("Cat", words.get(words.size() - 1));
    }
    
    /**
     * 
     */
    @Test (expected = IndexOutOfBoundsException.class)
    public void testSet() {
        assertEquals("Dog", words.set(0, "Frog"));
        assertEquals("Frog", words.get(0));
        assertEquals("Lizard", words.set(2, "Fish"));
        assertEquals("Fish", words.get(2));
        words.set(-1, "Error");
    }
    
    /**
     * 
     */
    @Test (expected = IndexOutOfBoundsException.class)
    public void testSet2() {
        assertEquals("Dog", words.set(0, "Frog"));
        assertEquals("Frog", words.get(0));
        assertEquals("Lizard", words.set(2, "Fish"));
        assertEquals("Fish", words.get(2));
        words.set(10, "Error");
    }
    
    /**
     * 
     */
    @Test
    public void testSize() {
        assertEquals(3, words.size());
        assertEquals(3, words2.size());
        words.remove();
        assertEquals(2, words.size());
        assertEquals(0, words3.size());
    }

    /**
     * 
     */
    @Test (expected = IndexOutOfBoundsException.class)
    public void testSublist() {
        assertTrue(words.addAll(words2));
        words3 = words.subList(2,6);
        System.out.println(words3);
        words3.subList(-1, 10);
    }
    
    /**
     * 
     */
    @Test (expected = IllegalArgumentException.class)
    public void testSublist2() {
        assertTrue(words.addAll(words2));
        words3 = words.subList(2,5);
        assertEquals("Lizard", words3.get(0));
        assertEquals("Apple", words3.get(1));
        assertEquals("Orange", words3.get(2));
        words3.subList(10, 1);
    }
    
    /*
     * words.add("Dog");
        words.add("Cat");
        words.add("Lizard");
        words2.add("Apple");
        words2.add("Orange");
        words2.add("Banana");
     */
    
    /**
     * 
     */
    @Test (expected = IndexOutOfBoundsException.class)
    public void testSublist3() {
        assertTrue(words.addAll(words2));
        words3 = words.subList(0,0);
        System.out.println(words);
        words3.subList(1, 10);
    }
    
    /**
     * 
     */
    @Test
    public void testToArray() {
        Object[] word = words.toArray();
        assertEquals("Cat", word[1]);
    }
    
    /**
     * 
     */
    @Test
    public void testToString() {
        assertEquals("[]", words3.toString());
        assertEquals("[Apple, Orange, Banana]", words2.toString());
        assertEquals("[Dog, Cat, Lizard]", words.toString());
    }
}

