package custom_collection;
class sLinkedList {
	    class Node {
	        int data;
	        Node next;
	        Node(int data) {
	            this.data = data;
	            this.next = null;
	        }
	    }

	    Node head = null;

	    // Insert at end
	    void insert(int value) {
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
	    
	    //Insert at front
	    void insertAtfront(int value) {
	    	Node newnode=new Node(value);
	    	if(head==null) {
	    		head=newnode;
	    	}
	    	else {
	    	newnode.next=head;
	    	head=newnode;
	    	}	
	    }

	// Display
	void display() {
	        Node temp = head;
	        while (temp != null) {
	            System.out.print(temp.data + " → ");
	            temp = temp.next;
	        }
	        System.out.println("null");
	    }
	}
	public class linkedlist {
	    public static void main(String[] args) {
	        sLinkedList sll = new sLinkedList();
	        sll.insert(10);
	        sll.insert(20);
	        sll.insert(30);
	        sll.insertAtfront(63);
	        sll.insertAtfront(89);
	        sll.display(); // 10 → 20 → 30 → null
	}
}
