/**
 * @author partner1
 */
public class BrokenRemoveLast<E> extends DoublyLinkedList<E> {
  @Override
  public E removeLast() {
    // Instead of throwing an exception when empty, returns null.
    if (super.size() == 0)
      return null;
    return super.removeLast();
  }
}
