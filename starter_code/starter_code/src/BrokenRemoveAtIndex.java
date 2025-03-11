/**
 * @author partner1
 */
public class BrokenRemoveAtIndex<E> extends DoublyLinkedList<E> {
  @Override
  public E remove(int index) {
    // Always removes the last element regardless of the given index.
    return super.remove(super.size() - 1);
  }
}
