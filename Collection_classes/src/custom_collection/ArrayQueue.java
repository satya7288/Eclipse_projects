package custom_collection;

	class QueueArray {
	    int[] queue;
	    int front, rear, capacity, count;

	    QueueArray(int size) {
	        capacity = size;
	        queue = new int[capacity];
	        front = 0;
	        rear = -1;
	        count = 0;
	    }

	    // Add element to queue
	    void enqueue(int item) {
	        if (isFull()) {
	            System.out.println("Queue Overflow");
	            return;
	        }
	        rear = (rear + 1) % capacity; // Circular increment
	        queue[rear] = item;
	        count++;
	        System.out.println(item + " added to queue");
	    }

	    // Remove element from queue
	    int dequeue() {
	        if (isEmpty()) {
	            System.out.println("Queue Underflow");
	            return -1;
	        }
	        int item = queue[front];
	        front = (front + 1) % capacity;
	        count--;
	        System.out.println(item + " removed from queue");
	        return item;
	    }

	    // Peek front element
	    int peek() {
	        if (isEmpty()) {
	            System.out.println("Queue is empty");
	            return -1;
	        }
	        return queue[front];
	    }

	    boolean isEmpty() {
	        return count == 0;
	    }

	    boolean isFull() {
	        return count == capacity;
	    }
	}

	public class ArrayQueue {
	    public static void main(String[] args) {
	        QueueArray q = new QueueArray(5);

	        q.enqueue(10);
	        q.enqueue(20);
	        q.enqueue(30);
	        System.out.println("Front element: " + q.peek());
	        q.dequeue();
	        q.enqueue(40);
	    }
	


}
