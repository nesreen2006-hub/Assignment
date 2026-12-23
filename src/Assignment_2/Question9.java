package Assignment_2;

public class Question9  {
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

    public void removeAtPosition(int pos) {
        if (head == null) return;
        if (pos == 0) { head = head.next; return; }

        Node temp = head;
        for (int i = 0; i < pos - 1 && temp != null; i++) temp = temp.next;

        if (temp == null || temp.next == null) {
            System.out.println("Position out of range!");
            return;
        }
        temp.next = temp.next.next;
    }

    public void printList() {
        Node temp = head;
        while (temp != null) { System.out.print(temp.data + " -> "); temp = temp.next; }
        System.out.println("null");
    }

    public static void main(String[] args) {
        RemoveAtPosition list = new RemoveAtPosition();
        list.add(10); list.add(20); list.add(30); list.add(40);
        System.out.print("Before: ");
        list.printList();

        list.removeAtPosition(1);
        System.out.print("After Remove at 1: ");
        list.printList();
    }
}

