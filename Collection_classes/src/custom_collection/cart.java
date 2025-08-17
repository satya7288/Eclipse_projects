package custom_collection;

public class cart {
	
	String[] dairy;
	int top;
	int cap;
	
	cart(int size){
		top=-1;
		cap=size;
		dairy=new String[cap];
	}
	
	void cart_add(String item) {
		dairy[++top]=item;
	}
	String cart_remove() {
		String remove=dairy[top--];
		System.out.println(remove+" :removed ");
		return remove;
	}
	void print() {
		for(int i=0;i<=top;i++) {
			System.out.print(dairy[i]+" ");
		}
	}
	boolean isEmpty() {
		if(top==-1) {
			return true;
		}
		return false;
	}
	public static void main(String[] args) {
		cart cc=new cart(3);
		cc.cart_add("milk");
		cc.cart_add("curd");
		cc.cart_add("yogurt");
		
		cc.cart_remove();
		
		cc.print();
		cc.cart_remove();
		cc.print();
		System.out.println();
		System.out.println(cc.isEmpty());
	}

}
