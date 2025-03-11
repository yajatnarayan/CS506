/**
 * @author partner1
 */
public class BrokenIsEmpty<E> extends DoublyLinkedList<E> {
  @Override
  public boolean isEmpty() {
    // Incorrectly always returns false, even when the list is empty.
    return false;
  }
}
