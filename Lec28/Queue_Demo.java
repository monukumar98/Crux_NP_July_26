package Lec28;

import java.util.*;

public class Queue_Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<Integer> ll = new LinkedList<>();
		ll.add(10);
		ll.add(5);
		ll.add(6);
		ll.add(34);
		ll.add(8);
		System.out.println(ll.remove());// removefirst;
		System.out.println(ll.poll());// removefirst;
		System.out.println(ll.peek());// 1st value view
		System.out.println(ll);
		Queue<Integer> q = new LinkedList<>();
		q .add(10);
		q .add(5);
		q .add(6);
		q .add(34);
		q .add(8);
		System.out.println(q.poll());
		System.out.println(q.peek());

	}

}
