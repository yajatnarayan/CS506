/**
 * @author partner1
 */
public class BrokenGetFirst<E> extends DoublyLinkedList<E> {
  @Override
  public E getFirst() {
    // Instead of throwing an exception when empty, returns null.
    if (super.size() == 0)
      return null;
    return super.getFirst();
  }
}
