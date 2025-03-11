import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DoublyLinkedListTest {
    /**
     * Use this to toggle between using the DoublyLinkedList class and your broken
     * classes.
     * You may submit with either true or false.
     */
    boolean SHOULD_FAIL = true;

    private DoublyLinkedList<Integer> list;

    @BeforeEach
    public void setUp() {
        list = new DoublyLinkedList<>();
    }

    // Tests for get

    /**
     * @author partner1
     * @see GetAtOutOfBoundsThrowsException
     */
    @Test
    public void testGetAtOutOfBoundsThrowsException() {
        if (SHOULD_FAIL)
            list = new GetAtOutOfBoundsThrowsException<>();
        list.addLast(1);
        list.addLast(2);
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(3));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
    }

    /**
     * @author partner1
     * @see BrokenGetAtIndex
     */
    @Test
    public void testGetAtIndex() {
        if (SHOULD_FAIL)
            list = new BrokenGetAtIndex<>();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        assertEquals(10, list.get(0));
        assertEquals(20, list.get(1));
        assertEquals(30, list.get(2));
    }

    // Tests for getFirst

    /**
     * @author partner1
     * @see BrokenGetFirst
     */
    @Test
    public void testGetFirstOnNonEmptyList() {
        if (SHOULD_FAIL)
            list = new BrokenGetFirst<>();
        list.addLast(100);
        list.addLast(200);
        assertEquals(100, list.getFirst());
    }

    /**
     * @author partner1
     * @see BrokenGetFirst
     */
    @Test
    public void testGetFirstOnEmptyListThrowsException() {
        if (SHOULD_FAIL)
            list = new BrokenGetFirst<>();
        assertThrows(java.util.NoSuchElementException.class, () -> list.getFirst());
    }

    // Tests for getLast

    /**
     * @author partner1
     * @see BrokenGetLast
     */
    @Test
    public void testGetLastOnNonEmptyList() {
        if (SHOULD_FAIL)
            list = new BrokenGetLast<>();
        list.addLast(300);
        list.addLast(400);
        assertEquals(400, list.getLast());
    }

    /**
     * @author partner1
     * @see BrokenGetLast
     */
    @Test
    public void testGetLastOnEmptyListThrowsException() {
        if (SHOULD_FAIL)
            list = new BrokenGetLast<>();
        assertThrows(java.util.NoSuchElementException.class, () -> list.getLast());
    }

    // Tests for isEmpty

    /**
     * @author partner1
     * @see BrokenIsEmpty
     */
    @Test
    public void testIsEmptyWhenCreated() {
        if (SHOULD_FAIL)
            list = new BrokenIsEmpty<>();
        assertTrue(list.isEmpty());
    }

    // Tests for add at index

    /**
     * @author partner1
     * @see BrokenAddAtIndexOutOfBounds
     */
    @Test
    public void testAddAtIndexOutOfBoundsThrowsException() {
        if (SHOULD_FAIL)
            list = new BrokenAddAtIndexOutOfBounds<>();
        list.addLast(1);
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(5, 99));
    }

    // Tests for addFirst

    /**
     * @author partner1
     * @see BrokenAddFirst
     */
    @Test
    public void testAddFirstAddsElement() {
        if (SHOULD_FAIL)
            list = new BrokenAddFirst<>();
        list.addFirst(55);
        assertEquals(55, list.getFirst());
        assertEquals(1, list.size());
    }

    // Tests for addLast

    /**
     * @author partner1
     * @see BrokenAddLast
     */
    @Test
    public void testAddLastAddsElement() {
        if (SHOULD_FAIL)
            list = new BrokenAddLast<>();
        list.addLast(66);
        assertEquals(66, list.getLast());
        assertEquals(1, list.size());
    }

    // Tests for remove at index

    /**
     * @author partner1
     * @see BrokenRemoveAtIndex
     */
    @Test
    public void testRemoveAtIndex() {
        if (SHOULD_FAIL)
            list = new BrokenRemoveAtIndex<>();
        list.addLast(11);
        list.addLast(22);
        list.addLast(33);
        int removed = list.remove(1);
        assertEquals(22, removed);
        assertEquals(2, list.size());
        assertEquals(11, list.get(0));
        assertEquals(33, list.get(1));
    }

    // Tests for removeFirst

    /**
     * @author partner1
     * @see BrokenRemoveFirst
     */
    @Test
    public void testRemoveFirstOnEmptyListThrowsException() {
        if (SHOULD_FAIL)
            list = new BrokenRemoveFirst<>();
        assertThrows(java.util.NoSuchElementException.class, () -> list.removeFirst());
    }

    /**
     * @author partner1
     * @see BrokenRemoveFirst
     */
    @Test
    public void testRemoveFirstReturnsCorrectValue() {
        if (SHOULD_FAIL)
            list = new BrokenRemoveFirst<>();
        list.addLast(77);
        list.addLast(88);
        int removed = list.removeFirst();
        assertEquals(77, removed);
        assertEquals(1, list.size());
        assertEquals(88, list.getFirst());
    }

    // Tests for removeLast

    /**
     * @author partner1
     * @see BrokenRemoveLast
     */
    @Test
    public void testRemoveLastOnEmptyListThrowsException() {
        if (SHOULD_FAIL)
            list = new BrokenRemoveLast<>();
        assertThrows(java.util.NoSuchElementException.class, () -> list.removeLast());
    }

    /**
     * @author partner1
     * @see BrokenRemoveLast
     */
    @Test
    public void testRemoveLastReturnsCorrectValue() {
        if (SHOULD_FAIL)
            list = new BrokenRemoveLast<>();
        list.addLast(101);
        list.addLast(202);
        int removed = list.removeLast();
        assertEquals(202, removed);
        assertEquals(1, list.size());
        assertEquals(101, list.getLast());
    }

    // Tests for set

    /**
     * @author partner1
     * @see BrokenSetAtIndex
     */
    @Test
    public void testSetAtIndex() {
        if (SHOULD_FAIL)
            list = new BrokenSetAtIndex<>();
        list.addLast(5);
        list.addLast(10);
        int oldVal = list.set(1, 15);
        assertEquals(10, oldVal);
        assertEquals(15, list.get(1));
    }

    // Tests for size after several operations

    /**
     * @author partner1
     * @see BrokenSize
     */
    @Test
    public void testSizeAfterOperations() {
        if (SHOULD_FAIL)
            list = new BrokenSize<>();
        assertEquals(0, list.size());
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        assertEquals(3, list.size());
        list.remove(1);
        assertEquals(2, list.size());
        list.addFirst(0);
        assertEquals(3, list.size());
    }
}
