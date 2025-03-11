/**
 * @author partner1
 */
public class BrokenGetLast<E> extends DoublyLinkedList<E> {
  @Override
  public E getLast() {
    // Instead of throwing an exception when empty, returns null.
    if (super.size() == 0)
      return null;
    return super.getLast();
  }
}
