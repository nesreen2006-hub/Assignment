package Assignment_2;

public class Question5 {
    private ConcatenateLists other;

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    Node head;

    public void add(int data) {
        Node newNode = new Node(data);
        if (head == null) { head = newNode; return; }
        Node temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = newNode;
    }

    public void concatenate(ConcatenateLists other) {
        this.other = other;
        if (head == null) { head = other.head; return; }
        if (other.head == null) return;
        Node temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = other.head;
    }

    public void printList() {
        Node temp = head;
        while (temp != null) { System.out.print(temp.data + " -> "); temp = temp.next; }
        System.out.println("null");
    }

    public static void main(String[] args) {
        ConcatenateLists list1 = new ConcatenateLists();
        list1.add(10); list1.add(20); list1.add(30);

        ConcatenateLists list2 = new ConcatenateLists();
        list2.add(40); list2.add(50);

        list1.concatenate(list2);
        System.out.print("After Concatenate: ");
        list1.printList();
    }
}

