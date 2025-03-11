/**
 * @author partner1
 * @see DoublyLinkedListTest#testAddFirstAddsElement
 */
public class BrokenAddFirst<E> extends DoublyLinkedList<E> {
  @Override
  public void addFirst(E e) {
    // Instead of adding the given element at the front,
    // add a fixed incorrect value (for Integer lists, 999) so the test fails.
    // This avoids throwing an exception.
    super.addFirst((E) Integer.valueOf(999));
  }
}
