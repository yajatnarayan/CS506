/**
 * @author partner1
 */
public class BrokenRemoveFirst<E> extends DoublyLinkedList<E> {
  @Override
  public E removeFirst() {
    // Instead of throwing an exception when empty, returns null.
    if (super.size() == 0)
      return null;
    return super.removeFirst();
  }
}
