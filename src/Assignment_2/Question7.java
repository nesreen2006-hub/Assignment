package Assignment_2;

public class Question7  {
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

    public int search(int key) {
        Node temp = head;
        int position = 0;
        while (temp != null) {
            if (temp.data == key) return position;
            temp = temp.next;
            position++;
        }
        return -1;
    }

    public static void main(String[] args) {
        SearchElement list = new SearchElement();
        list.add(10); list.add(20); list.add(30); list.add(40);

        System.out.println("Position of 30: " + list.search(30));
        System.out.println("Position of 100: " + list.search(100));
    }
}

