package linkedlist;

public class LinkedList {

    public static class Node {
        int data;
        Node next;
        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // ❌ Remove static —> ✅ Make instance variables
    public static  Node head;
    public static  Node tail;
    public static int size;

    // Add node at the beginning
    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
        size++; // ✅ Update size
    }

    // Add node at the end        
    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++; // ✅ Update size
        System.out.println("Linked list size = " + size);

    }

    // Remove the first node
    public int removeFirst() {
        if (size == 0) { // ✅ Now this check is reliable
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        } if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--; // ✅ Decrement size
        return val;
    }

    // Print the list
    public void print() {
        Node temp = head;
        if (temp == null) {
            System.out.println("LL is empty");
            return;
        }
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.print();                // LL is empty
        ll.addFirst(1);
        ll.print();                // 1 -> null
        ll.addFirst(2);
        ll.addFirst(3);
        ll.addFirst(4);
        ll.print();                // 4 -> 3 -> 2 -> 1 -> null
        ll.addLast(6);
        ll.addLast(7);
        ll.addLast(8);
        ll.print();                // 4 -> 3 -> 2 -> 1 -> 6 -> 7 -> 8 -> null
        ll.removeFirst();
        ll.print();                // 3 -> 2 -> 1 -> 6 -> 7 -> 8 -> null
    }
}

