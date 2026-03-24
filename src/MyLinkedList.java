public class MyLinkedList<E> {

    // -------------------------------------------------------
    // Inner Node class
    // -------------------------------------------------------
    private static class Node<E> {
        E data;
        Node<E> next;
        Node<E> prev;

        Node(E data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    // -------------------------------------------------------
    // Properties
    // -------------------------------------------------------
    private Node<E> first;  // head of the list
    private Node<E> last;   // tail of the list
    private int size;       // number of elements

    // -------------------------------------------------------
    // Constructor
    // -------------------------------------------------------
    public MyLinkedList() {
        first = null;
        last  = null;
        size  = 0;
    }

    // -------------------------------------------------------
    // size() - returns number of elements
    // -------------------------------------------------------
    public int size() {
        return size;
    }

    // -------------------------------------------------------
    // isEmpty() - returns true if list has no elements
    // -------------------------------------------------------
    public boolean isEmpty() {
        return size == 0;
    }

    // -------------------------------------------------------
    // add(E e) - appends element to end of list
    // -------------------------------------------------------
    public void add(E e) {
        Node<E> newNode = new Node<>(e);

        if (isEmpty()) {
            first = newNode;
            last  = newNode;
        } else {
            newNode.prev = last;
            last.next    = newNode;
            last         = newNode;
        }
        size++;
    }

    // -------------------------------------------------------
    // add(int index, E e) - inserts element at given index
    // -------------------------------------------------------
    public void add(int index, E e) {
        checkIndexForAdd(index);

        if (index == size) {
            add(e);           // append to end
            return;
        }

        Node<E> newNode = new Node<>(e);

        if (index == 0) {
            // Insert at beginning
            newNode.next  = first;
            first.prev    = newNode;
            first         = newNode;
        } else {
            Node<E> current = getNode(index);
            Node<E> prevNode = current.prev;

            newNode.next  = current;
            newNode.prev  = prevNode;
            prevNode.next = newNode;
            current.prev  = newNode;
        }
        size++;
    }

    // -------------------------------------------------------
    // addFirst(E e) - inserts element at beginning
    // -------------------------------------------------------
    public void addFirst(E e) {
        add(0, e);
    }

    // -------------------------------------------------------
    // addLast(E e) - appends element to end
    // -------------------------------------------------------
    public void addLast(E e) {
        add(e);
    }

    // -------------------------------------------------------
    // get(int index) - returns element at index
    // -------------------------------------------------------
    public E get(int index) {
        checkIndex(index);
        return getNode(index).data;
    }

    // -------------------------------------------------------
    // getFirst() - returns first element
    // -------------------------------------------------------
    public E getFirst() {
        if (isEmpty()) throw new RuntimeException("List is empty");
        return first.data;
    }

    // -------------------------------------------------------
    // getLast() - returns last element
    // -------------------------------------------------------
    public E getLast() {
        if (isEmpty()) throw new RuntimeException("List is empty");
        return last.data;
    }

    // -------------------------------------------------------
    // set(int index, E e) - replaces element at index
    // -------------------------------------------------------
    public E set(int index, E e) {
        checkIndex(index);
        Node<E> node = getNode(index);
        E oldData = node.data;
        node.data = e;
        return oldData;
    }

    // -------------------------------------------------------
    // remove(int index) - removes element at index
    // -------------------------------------------------------
    public E remove(int index) {
        checkIndex(index);

        Node<E> toRemove = getNode(index);

        if (size == 1) {
            first = null;
            last  = null;
        } else if (toRemove == first) {
            first      = first.next;
            first.prev = null;
        } else if (toRemove == last) {
            last      = last.prev;
            last.next = null;
        } else {
            toRemove.prev.next = toRemove.next;
            toRemove.next.prev = toRemove.prev;
        }

        size--;
        return toRemove.data;
    }

    // -------------------------------------------------------
    // remove(Object o) - removes first occurrence of element
    // -------------------------------------------------------
    public boolean remove(Object o) {
        Node<E> current = first;

        while (current != null) {
            if (current.data.equals(o)) {
                if (current == first) {
                    remove(0);
                } else if (current == last) {
                    remove(size - 1);
                } else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                    size--;
                }
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // -------------------------------------------------------
    // removeFirst() - removes and returns first element
    // -------------------------------------------------------
    public E removeFirst() {
        if (isEmpty()) throw new RuntimeException("List is empty");
        return remove(0);
    }

    // -------------------------------------------------------
    // removeLast() - removes and returns last element
    // -------------------------------------------------------
    public E removeLast() {
        if (isEmpty()) throw new RuntimeException("List is empty");
        return remove(size - 1);
    }

    // -------------------------------------------------------
    // contains(Object o) - returns true if element exists
    // -------------------------------------------------------
    public boolean contains(Object o) {
        return indexOf(o) >= 0;
    }

    // -------------------------------------------------------
    // indexOf(Object o) - returns index of first occurrence
    // -------------------------------------------------------
    public int indexOf(Object o) {
        Node<E> current = first;
        int index = 0;

        while (current != null) {
            if (current.data.equals(o)) return index;
            current = current.next;
            index++;
        }
        return -1;
    }

    // -------------------------------------------------------
    // clear() - removes all elements
    // -------------------------------------------------------
    public void clear() {
        first = null;
        last  = null;
        size  = 0;
    }

    // -------------------------------------------------------
    // toString() - returns string representation
    // -------------------------------------------------------
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<E> current = first;

        while (current != null) {
            sb.append(current.data);
            if (current.next != null) sb.append(", ");
            current = current.next;
        }

        sb.append("]");
        return sb.toString();
    }

    // -------------------------------------------------------
    // Private helper: get node at index
    // -------------------------------------------------------
    private Node<E> getNode(int index) {
        Node<E> current;

        // Traverse from nearest end for efficiency
        if (index < size / 2) {
            current = first;
            for (int i = 0; i < index; i++)
                current = current.next;
        } else {
            current = last;
            for (int i = size - 1; i > index; i--)
                current = current.prev;
        }
        return current;
    }

    // -------------------------------------------------------
    // Private helper: validate index for get/set/remove
    // -------------------------------------------------------
    private void checkIndex(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException(
                    "Index: " + index + ", Size: " + size);
    }

    // -------------------------------------------------------
    // Private helper: validate index for add
    // -------------------------------------------------------
    private void checkIndexForAdd(int index) {
        if (index < 0 || index > size)
            throw new IndexOutOfBoundsException(
                    "Index: " + index + ", Size: " + size);
    }

    // -------------------------------------------------------
    // Main - test all methods
    // -------------------------------------------------------
    public static void main(String[] args) {

        MyLinkedList<String> list = new MyLinkedList<>();

        // Test add()
        list.add("Cat");
        list.add("Dog");
        list.add("Bird");
        System.out.println("After add Cat, Dog, Bird: " + list);

        // Test add(index, e)
        list.add(1, "Fish");
        System.out.println("After add(1, Fish):       " + list);

        // Test addFirst / addLast
        list.addFirst("Ant");
        list.addLast("Emu");
        System.out.println("After addFirst/addLast:   " + list);

        // Test get
        System.out.println("get(0): " + list.get(0));
        System.out.println("get(3): " + list.get(3));

        // Test set
        list.set(2, "Frog");
        System.out.println("After set(2, Frog):       " + list);

        // Test remove(index)
        list.remove(0);
        System.out.println("After remove(0):          " + list);

        // Test remove(object)
        list.remove("Emu");
        System.out.println("After remove(Emu):        " + list);

        // Test contains / indexOf
        System.out.println("contains(Dog): " + list.contains("Dog"));
        System.out.println("indexOf(Bird): " + list.indexOf("Bird"));

        // Test size
        System.out.println("size(): " + list.size());

        // Test clear
        list.clear();
        System.out.println("After clear(): " + list);
        System.out.println("isEmpty(): " + list.isEmpty());
    }
}