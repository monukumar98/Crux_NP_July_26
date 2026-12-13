package Lec25;

import java.util.Stack;

public class Maximal_Rectangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char[][] matrix = {{'1', '0', '1', '0', '0'},
				           {'1', '0', '1', '1', '1'}, 
				           {'1', '1', '1', '1', '1'}, 
				           {'1', '0', '0', '1', '0'}};
		
		int [] ans = new int [matrix.length];
		int area=0;
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[0].length; j++) {
				if(matrix[i][j]=='1') {
					ans[j]++;
				}
				else {
					ans[j]=0;
				}
			}
			// 
			area=Math.max(area, largest_Rectangle(ans));
		}
	}
	public static int largest_Rectangle(int[] heights) {
		Stack<Integer> st = new Stack<>();
		int area = 0;
		for (int i = 0; i < heights.length; i++) {
			while (!st.isEmpty() && heights[i] < heights[st.peek()]) {
				int r = i, h = heights[st.pop()];
				if (st.isEmpty()) {
					area = Math.max(area, h * r);
				} else {
					int l = st.peek();
					area = Math.max(area, h * (r - l - 1));
				}
			}
			st.push(i);

		}
		int r = heights.length;
		while (!st.isEmpty()) {
			int h = heights[st.pop()];
			if (st.isEmpty()) {
				area = Math.max(area, h * r);
			} else {
				int l = st.peek();
				area = Math.max(area, h * (r - l - 1));
			}
		}
		return area;

	}

}
