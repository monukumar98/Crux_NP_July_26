package Lec28;

import java.util.LinkedList;

public class LinkedList_Java {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<Integer> ll = new LinkedList<>();
		ll.add(10);
		ll.addFirst(1);
		ll.add(1, -2);
		System.out.println(ll);
		System.out.println(ll.get(1));
		System.out.println(ll.remove());// removefirst;
		System.out.println(ll.remove(1));
		System.out.println(ll);

	}

}
