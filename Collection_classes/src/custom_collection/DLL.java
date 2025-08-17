package custom_collection;

import java.util.HashMap;

class SingleLinkedList {
    class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head = null;

    // 1. Insert at END
    void insertAtEnd(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    // 2. Insert at BEGINNING
    void insertAtBeginning(int value) {
        Node newNode = new Node(value);
        newNode.next = head;
        head = newNode;
    }

    // 3. Insert at a POSITION
    void insertAtPosition(int value, int position) {
        Node newNode = new Node(value);

        if (position == 1) { // insert at head
            newNode.next = head;
            head = newNode;
            return;
        }

        Node temp = head;
        for (int i = 1; i < position - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Position out of range!");
        } else {
            newNode.next = temp.next;
            temp.next = newNode;
        }
    }

    // 4. Delete at BEGINNING
    void deleteAtBeginning() {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }
        head = head.next; // move head to next node
    }

    // 5. Delete at END
    void deleteAtEnd() {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }
        if (head.next == null) { // only one node
            head = null;
            return;
        }
        Node temp = head;
        while (temp.next.next != null) { // stop before last node
            temp = temp.next;
        }
        temp.next = null; // unlink last
    }


    
    // 9. Display list
    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " → ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}

public class DLL {
    public static void main(String[] args) {
        SingleLinkedList sll = new SingleLinkedList();
/*
        sll.insertAtEnd(10);
        sll.insertAtEnd(20);
        sll.insertAtEnd(30);
        sll.display(); 

     
        sll.insertAtBeginning(5);
        sll.display(); 

        
        sll.insertAtPosition(15, 3);
        sll.display(); 

      
        sll.deleteAtBeginning();
        sll.display(); 
        */
        HashMap map=new HashMap();
        map.put("s", "satya");
        map.put(2,"sff");
        String k="s";
        int cap=16;
        int key=k.hashCode();
        int hash=Math.abs(key % cap);
        
        System.out.println(key+"--"+hash);
    }
}
