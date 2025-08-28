class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class LinkedList {
    Node head = null;

    void insertBigining(int data) {
        Node newnode = new Node(data);
        newnode.next = head;
        head = newnode;
    }

    void insertingLast(int data) {
        if (head == null) {
            insertBigining(data);
            return;
        }
        Node newdata = new Node(data);
        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newdata;
    }

    void insertMiddle(int index, int data) {
        if (index < 0) {
            System.out.println("error");
            return;
        }
        Node temp = head;
        for (int i = 0; i < index - 1 && temp != null; i++) {
            temp = temp.next;
        }
        if (temp == null) {
            System.out.println("Index out of range");
            return;
        }
        Node newnode = new Node(data);
        newnode.next = temp.next;
        temp.next = newnode;
    }

    void delete(int data) {
        if (head == null) return;

        if (head.data == data) {
            head = head.next;
            return;
        }

        Node temp = head;
        while (temp.next != null && temp.next.data != data) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Data not found");
        } else {
            temp.next = temp.next.next;
        }
    }

    void diplay() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.insertBigining(1);
        list.insertBigining(2);
        list.insertBigining(3);
        list.insertingLast(4);
        list.insertMiddle(2, 8);

        list.diplay();
        list.delete(4);
        list.diplay();
    }
}
