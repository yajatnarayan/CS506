/**
 * @author partner1
 * @see DoublyLinkedListTest#testSetAtIndex
 */
public class BrokenSetAtIndex<E> extends DoublyLinkedList<E> {
  @Override
  public E set(int index, E element) {
    // Instead of updating the element and returning the old value,
    // simply return the old value without performing the update.
    // This will cause the subsequent get() to return the original value.
    return super.get(index);
  }
}
