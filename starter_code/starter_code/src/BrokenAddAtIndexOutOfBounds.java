/**
 * @author partner1
 */
public class BrokenAddAtIndexOutOfBounds<E> extends DoublyLinkedList<E> {
  @Override
  public void add(int index, E element) {
    // Instead of throwing an exception for an out-of-bounds index, adds the element to the end.
    if(index < 0 || index > super.size()){
      super.addLast(element);
    } else {
      super.add(index, element);
    }
  }
}
