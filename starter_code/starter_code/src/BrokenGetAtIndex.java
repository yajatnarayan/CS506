/**
 * @author partner1
 */
public class BrokenGetAtIndex<E> extends DoublyLinkedList<E> {
  @Override
  public E get(int index) {
    // Always returns the first element regardless of the requested index.
    return super.get(0);
  }
}
