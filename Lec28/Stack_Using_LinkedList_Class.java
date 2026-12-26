package Lec28;

import java.util.LinkedList;

public class Stack_Using_LinkedList_Class {
	private LinkedList<Integer> ll;

	public Stack_Using_LinkedList_Class() {
		// TODO Auto-generated constructor stub
		ll = new LinkedList<>();
	}

	public void push(int x) {
		ll.addFirst(x);

	}

	public int pop() {
		return ll.remove();// removefirst;
	}

	public int peek() {
		return ll.getFirst();// ll.get(0);
	}

	public int size() {
		return ll.size();
	}

}
