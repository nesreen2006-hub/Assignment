package Assignment_2;

public class Question6 {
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

    public void rotateRight(int k) {
        if (head == null || head.next == null || k == 0) return;

        int length = 1;
        Node tail = head;
        while (tail.next != null) { tail = tail.next; length++; }

        k = k % length;
        if (k == 0) return;

        Node newTail = head;
        for (int i = 0; i < length - k - 1; i++) newTail = newTail.next;

        Node newHead = newTail.next;
        newTail.next = null;
        tail.next = head;
        head = newHead;
    }

    public void printList() {
        Node temp = head;
        while (temp != null) { System.out.print(temp.data + " -> "); temp = temp.next; }
        System.out.println("null");
    }

    public static void main(String[] args) {
        RotateRight list = new RotateRight();
        list.add(10); list.add(20); list.add(30); list.add(40); list.add(50);
        System.out.print("Before: ");
        list.printList();

        list.rotateRight(2);
        System.out.print("After Rotate by 2: ");
        list.printList();
    }
}

