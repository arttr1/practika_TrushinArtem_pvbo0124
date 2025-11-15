public class SinglyLinkedList {
    private Node head;

    public SinglyLinkedList() {
        this.head = null;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void add(Student data) {
        Node newNode = new Node(data);
        if (isEmpty()) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        System.out.println("Элемент добавлен.");
    }

    public void remove(String name) {
        if (isEmpty()) return;

        if (head.data.getName().equals(name)) {
            head = head.next;
            System.out.println("Элемент удален.");
            return;
        }

        Node current = head;
        while (current.next != null) {
            if (current.next.data.getName().equals(name)) {
                current.next = current.next.next;
                System.out.println("Элемент удален.");
                return;
            }
            current = current.next;
        }
        System.out.println("Элемент не найден.");
    }

    public void printList() {
        if (isEmpty()) {
            System.out.println("Список пуст.");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public void clear() {
        head = null;
        System.out.println("Список очищен.");
    }
}