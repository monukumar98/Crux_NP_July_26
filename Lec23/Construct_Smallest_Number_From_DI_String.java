package Lec23;

import java.util.Stack;

public class Construct_Smallest_Number_From_DI_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String pattern = "IIIDIDDD";
	}

	public static String smallest_Number(String pattern) {
		int[] a = new int[pattern.length() + 1];
		int c = 1;
		Stack<Integer> st = new Stack<>();
		for (int i = 0; i <= pattern.length(); i++) {
			if (i == pattern.length() || pattern.charAt(i) == 'I') {
				a[i] = c++;
				while(!st.isEmpty()) {
					a[st.pop()] = c++;
				}
			} else {
				st.push(i);
			}
		}
		String s="";
		for (int i = 0; i < a.length; i++) {
			s=s+a[i];
		}
		return s;

	}
}
