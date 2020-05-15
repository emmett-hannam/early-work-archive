import static org.junit.Assert.*;


import org.junit.Test;
import org.junit.Before;
import org.junit.After;

/**
 * 
 * @author Emmett Hannam 
 * @version 10/24/2019
 */
public class MyArrayListTest {
    private MyArrayList<String> list;
    private MyArrayList<String> list2;
    private MyArrayList<String> list3;
    private MyArrayList<String> list4;
    private MyArrayList<Integer> list5;

    /**
     * jyytmhgkutkudyu,fgj,fgj,j,f,jhj,hn
     * 
     */
    @Before
    public void setUpArray() {
        list = new MyArrayList<>();
        list.add("Math");
        list.add("History");
        list.add("Science"); 

        list2 = new MyArrayList<>();
        list2.add("Science");
        list2.add("History");

        list3 = new MyArrayList<>();

        list4 = new MyArrayList<>();
        list4.add("Math");
        list4.add("History");
        list4.add("Science"); 
        
        list5 = new MyArrayList<>();
        list5.add(5);
    }

    /**
     * 
     * ghjk
     */
    @After
    public void clearHistory() {
        list = null;
    }

    /**
     * gjh
     * 
     */
    @Test
    public void testMyArrayListConstructor1() {
        MyArrayList<String> tList = new MyArrayList<>(0);
        assertEquals(0, tList.size());
        tList.add("Space expander");
    }

    /**
     * 
     * jk,
     */
    @Test (expected = NegativeArraySizeException.class)
    public void testMyArrayListConstructor2() {
        MyArrayList<String> tList = new MyArrayList<>(4);
        assertEquals(0, tList.size());
        tList = new MyArrayList<>(-4);
    }

    /**
     * o87
     * 
     */
    @Test
    public void testMyArrayListConstructor3() {
        MyArrayList<String> tList = new MyArrayList<>(list);
        assertEquals(list.size(), tList.size());
        assertEquals("Science", tList.get(2));
    }

    /**
     * hgfd
     * 
     */
    @Test 
    public void testAdd1() {
        assertTrue(list.add("b"));
        assertTrue(list.add("bl"));
        assertTrue(list.add("bla"));
        assertTrue(list.add("blahii"));
        assertTrue(list.add("blahk"));
        assertTrue(list.add("blahh"));
    }

    /**
     * hgfd
     * 
     */
    @Test (expected = IndexOutOfBoundsException.class)
    public void testAdd2() {
        list.add(1, "blah");
        list.add(2, "blahf");
        list.add(3, "blahf");
        list.add(0, "blahd");
        assertEquals("blahd", list.get(0));
        list.add(list.size(), "blahh");
        assertEquals("blahh", list.get(list.size() - 1));
        list.add(-1, "negative");
    }

    /**
     * hgfd
     * 
     */
    @Test (expected = IndexOutOfBoundsException.class)
    public void testAdd3() {
        list.add(0, "blah");
        list.add(list.size(), "blahh");
        assertEquals("blah", list.get(0));
        assertEquals("blahh", list.get(list.size() - 1));
        list.add(19, "positive");
    }

    /**
     * hgfd
     * 
     */
    @Test 
    public void testAddAll() {
        assertTrue(list.addAll(list2));
        assertEquals(list.get(4), list.get(1));
    }

    /**
     * hgfd
     * 
     */
    @Test (expected = IndexOutOfBoundsException.class)
    public void testAddAll2() {
        list.addAll(list4);
        assertTrue(list.addAll(1, list2));
        assertEquals(list.get(4), list4.get(2));
        assertEquals(6, list.size());
        list.addAll(-1, list2);
    }

    /**
     * hgfd
     * 
     */
    @Test (expected = IndexOutOfBoundsException.class)
    public void testAddAll22() {
        list.addAll(list4);
        assertTrue(list.addAll(1, list2));
        assertEquals(list.get(4), list4.get(2));
        list.addAll(100, list2);
    }

    /**
     * hgfd
     * 
     */
    @Test
    public void testClear() {
        list.clear();
        assertEquals(0, list.size());
    }

    /**
     * hgfd
     * 
     */
    @Test
    public void testContains() {
        assertTrue(list.contains("Science"));
        assertTrue(list.contains("Math"));
        assertTrue(list.contains("History"));
        assertFalse(list.contains("Hist"));
    }

    /**
     * hgfd
     * 
     */
    @Test
    public void testEquals() {
        assertTrue(list.equals(list4));
        assertFalse(list.equals(6));
        assertFalse(list.equals(list2));
        list2.add("digga");
        assertFalse(list.equals(list2));
    }

    /**
     * hgfd
     * 
     */
    @Test (expected = IndexOutOfBoundsException.class)
    public void testGet1() {
        assertEquals("Science", list.get(2));
        assertEquals("History", list.get(1));
        assertEquals("Math", list.get(0));
        list.get(1000);
    }

    /**
     * hgfd
     * 
     */
    @Test (expected = IndexOutOfBoundsException.class)
    public void testGet2() {
        assertEquals("History", list.get(1));   
        list.get(-1000);
    }

    /**
     * hgfd
     * 
     */
    @Test
    public void testIndexOf() {
        assertEquals( 1, list.indexOf("History") );
        assertEquals( -1, list.indexOf("Hisory") );
    }

    /**
     * hgfd
     * 
     */
    @Test
    public void testIsEmpty() {
        assertFalse(list.isEmpty());
        assertTrue(list3.isEmpty());
    }

    /**
     * hgfd
     * 
     */
    @Test
    public void testLastIndexOf() {
        assertEquals( 1, list.lastIndexOf("History") );
        assertEquals( -1, list.lastIndexOf("ligma") );
    }

    /**
     * hgfd
     * 
     */
    @Test ( expected = IndexOutOfBoundsException.class )
    public void testRemove() {
        assertEquals( "History", list.remove(1) );
        list.remove(12);
    }

    /**
     * hgfd
     * 
     */
    @Test ( expected = IndexOutOfBoundsException.class )
    public void testRemove12() {
        assertEquals("History", list.remove(1));
        assertEquals("Science", list.remove(1));
        list.remove(-12);
    }

    /**
     * hgfd
     * 
     */
    @Test 
    public void testRemove2() {
        assertTrue( list.remove("History") );
        assertFalse( list.remove("Hist") );
    }

    /**
     * hgfd
     * 
     */
    @Test 
    public void testRemoveAll() {
        assertTrue( list.removeAll(list2) );
        //6666666666
        assertFalse( list3.removeAll(list2) );
        assertFalse( list2.removeAll(list3) );
    }

    /**
     * hgfd
     * 
     */
    @Test ( expected = IndexOutOfBoundsException.class )
    public void testSet() {
        list.set( 1, "dog");
        assertEquals( "dog", list.get(1) );
        list.set( 20, "j" );
    }

    /**
     * hgfd
     * 
     */
    @Test (expected = IndexOutOfBoundsException.class)
    public void testSet2() {
        list.set( 1, "dog" );
        assertEquals("dog", list.get(1) );
        list.set( -20, "j" );
    }

    /**
     * 
     * dsgdggnb
     */
    @Test ( expected = IndexOutOfBoundsException.class )
    public void testSubList1() {
        list3.add("History");
        list3.add("Science");
        assertEquals( list3, list.subList(1, 3));
        list.subList(3, 1);
    }

    /**
     * 
     * dsgdggnb
     */
    @Test ( expected = IndexOutOfBoundsException.class )
    public void testSubList2() {
        list3.add("History");
        list3.add("Science");
        assertEquals(list3, list.subList(1, 3));
        list3.subList(21, 69);
    }

    /**
     * 
     * dsgdggnb
     */
    @Test ( expected = IndexOutOfBoundsException.class )
    public void testSubList3() {
        list3.add("History");
        list3.add("Science");
        assertEquals( list3, list.subList(1, 3));
        list.subList(20, 1);
    }

    /**
     * 
     * dsgdggnb
     */
    @Test ( expected = IndexOutOfBoundsException.class )
    public void testSubList4() {
        list3.add("History");
        list3.add("Science");
        assertEquals( list3, list.subList(1, 3));
        list.subList(-3, 1);
    }

    /**
     * 
     * dsgdggnb
     */
    @Test ( expected = IndexOutOfBoundsException.class )
    public void testSubList5() {
        list3.add("History");
        list3.add("Science");
        assertEquals( list3, list.subList(1, 3));
        list.subList(2, 10);
    }

    /**
     * 
     * dsgdggnb
     */
    @Test ( expected = IndexOutOfBoundsException.class )
    public void testSubList6() {
        list3.add("History");
        list3.add("Science");
        assertEquals( list3, list.subList(1, 3));
        list.subList(3, -1);
    }

    /**
     * 
     * dsgdggnb
     */
    @Test ( expected = IndexOutOfBoundsException.class )
    public void testSubList7() {
        list3.add("History");
        list3.add("Science");
        assertEquals( list3, list.subList(1, 3));
        list.subList(3, 10);
    }

    /**
     * 
     * dsgdggnb
     */
    @Test ( expected = IndexOutOfBoundsException.class )
    public void testSubList8() {
        list3.add("History");
        list3.add("Science");
        assertEquals( list3, list.subList(1, 3));
        list.subList(9, 10);
    }

    /**
     * 
     * gggrrt
     */
    @Test
    public void testToArray() {
        Object[] temp = list.toArray();
        list.trimToSize();
        assertArrayEquals(temp, list.toArray());
    }

    /**
     * 
     * gggrrt
     */
    @Test
    public void testToString() {
        assertEquals("[]", list3.toString());
        assertEquals("[Math, History, Science]", list.toString());
    }

    /**
     * 
     * fferfg
     */
    @Test
    public void testTrimToSize() {
        assertEquals(3, list.size());
        list.trimToSize();
        assertEquals(3, list.size());
    }
    
    /**
     * 
     * efger
     */
    @Test
    public void testIntegerGeneric() {
        list5.add(6);
        list5.add(new Integer(4));
        list5.remove(0);
        assertEquals(6, list5.remove(0));
    }

}
