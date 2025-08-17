package custom_collection;

public class Stack_class1 {
	
	int capacity;
	int top;
	int[] ss;
	
	Stack_class1(int size){
		capacity=size;
		top=-1;
		ss=new int[capacity];
	}

	void add(int value) {
		if(top==capacity-1) {
			System.out.println("stack overflow");
			return;
		}
		ss[++top]=value;	
	}
	
	int remove() {
		int removevalue=ss[top--];
		System.out.println(removevalue+" :This value removed");
		return removevalue;
	}
	public static void main(String[] args) {
		Stack_class1 ss=new Stack_class1(6);
		ss.add(96);
		ss.add(85);
		ss.add(3);
		ss.add(88);
		ss.add(75);
		ss.add(30);
		
		ss.remove();
		
		//ss.pop
		//ss.add(88);
		System.out.println("added successfully");
		ss.remove();
	}
}
