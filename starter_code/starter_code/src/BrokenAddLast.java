/**
 * @author partner1
 * @see DoublyLinkedListTest#testAddLastAddsElement
 */
public class BrokenAddLast<E> extends DoublyLinkedList<E> {
  @Override
  public void addLast(E e) {
    // Instead of adding the given element at the end,
    // add a fixed incorrect value (for Integer lists, 888) so the test fails.
    // This avoids throwing an exception.
    super.addLast((E) Integer.valueOf(888));
  }
}
