package Assignment_2;

public class Question8 {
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

    public int indexOf(int value) {
        Node temp = head;
        int index = 0;
        while (temp != null) {
            if (temp.data == value) return index;
            temp = temp.next;
            index++;
        }
        return -1;
    }

    public static void main(String[] args) {
        FindIndex list = new FindIndex();
        list.add(10); list.add(20); list.add(30); list.add(40);

        System.out.println("Index of 20: " + list.indexOf(20));
        System.out.println("Index of 99: " + list.indexOf(99));
    }
}

