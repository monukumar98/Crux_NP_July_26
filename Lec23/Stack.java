package Lec23;

public class Stack {
	protected int[] arr;
	private int idx;

	public Stack() {
		// TODO Auto-generated constructor stub
		this(5);
	}

	public Stack(int n) {
		// TODO Auto-generated constructor stub
		arr = new int[n];
		idx = -1;
	}

	// O(1)
	public boolean isEmpty() {
		return this.idx == -1;
	}

	// O(1)
	public boolean isfull() {
		return size() == arr.length;
	}

	// O(1)
	public int size() {
		return idx + 1;
	}

	// O(1)
	public void push(int x) throws Exception{
		if (isfull()) {
			throw new Exception("Stack full hogya hai");
		}
		arr[++idx] = x;
	}

	// O(1)
	public int pop() throws Exception {
		if (isEmpty()) {
			throw new Exception("Stack Empty hogya hai");
		}
		return arr[idx--];
	}

	// O(1)
	public int peek() throws Exception {
		if (isEmpty()) {
			throw new Exception("Stack Empty hogya hai");
		}
		return arr[idx];
	}

	public void display() {
		for (int i = 0; i <= idx; i++) {
			System.out.print(arr[i] + " ");
		}
	}

}
