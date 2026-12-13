package Lec23;

public class Queue {
	protected int[] arr;
	protected int front;
	private int size;

	public Queue() {
		// TODO Auto-generated constructor stub
		this(5);
	}

	public Queue(int n) {
		// TODO Auto-generated constructor stub
		arr = new int[n];

	}

	// O(1)
	public boolean isEmpty() {
		return size == 0;
	}

	// O(1)
	public boolean isfull() {
		return size == arr.length;
	}

	// O(1)
	public int size() {
		return size;
	}

	// O(1)
	public void Enqueue(int x) throws Exception {
		if(isfull()) {
			throw new Exception("Queue full hai");
		}
		int idx = (front + size) % arr.length;
		arr[idx] = x;
		size++;
	}

	// O(1)
	public int Dequeue() throws Exception {
		if(isEmpty()) {
			throw new Exception("Queue Empty hai");
		}
		int x = arr[front];
		front = (front + 1) % arr.length;
		size--;
		return x;
	}

	// O(1)
	public int getfront() throws Exception {
		if(isEmpty()) {
			throw new Exception("Queue Empty hai");
		}
		return arr[front];
	}

	public void Display() {
		for (int i = 0; i < size; i++) {
			int idx = (front + i) % arr.length;
			System.out.print(arr[idx]+" ");
		}
		System.out.println();
		
	}
}














