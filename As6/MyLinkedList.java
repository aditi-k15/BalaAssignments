package As6;

class Node<E> {
    E data;
    Node<E> next;
    Node(E data) {
        this.data = data;
        this.next = null;
    }
}
class MyLinkedList<E> {
    private Node<E> head;
    private int size;
    public void add(E element) {
        Node<E> newNode = new Node<>(element);if (head == null) {
            head = newNode;
        } else {
            Node<E> current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }
    public E get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        Node<E> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }
    public void remove(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        if (index == 0) {
            head = head.next;
        } else {
            Node<E> current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            current.next = current.next.next;
        }
        size--;
    }
    public int size() {
        return size;
    }
    public static void main(String[] args) {
        MyLinkedList<String> list = new MyLinkedList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        list.add("Date");
        System.out.println("Item at index 2: " + list.get(2));
        list.remove(1);
        System.out.println("Item at index 1 after removal: " + list.get(1));
        System.out.println("List size: " + list.size());
    }
}

