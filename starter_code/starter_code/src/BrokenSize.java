/**
 * @author partner1
 */
public class BrokenSize<E> extends DoublyLinkedList<E> {
  @Override
  public int size() {
    // Incorrectly returns the actual size plus one.
    return super.size() + 1;
  }
}
