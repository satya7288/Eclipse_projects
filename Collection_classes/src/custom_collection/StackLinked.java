package custom_collection;

public class StackLinked {
	class Node{
		int data;
		Node next;
		Node(int data){
			this.data=data;
		}
	}
	Node top=null;
	
	void push(int value) {
		Node newnode=new Node(value);
		newnode.next=top;
		top=newnode;	
	}

	int pop() {
		if(top==null) {
			System.out.println("Stack underflow");
			return -1;
		}
		int val=top.data;
		top=top.next;
		return val;
	}
	void display() {
		if (top == null) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.print("Stack elements: ");
        Node temp = top;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
	}
	public static void main(String[] args) {
		StackLinked sl=new StackLinked();
		sl.push(55);
		sl.push(0);
		sl.display();
		
	}
}
