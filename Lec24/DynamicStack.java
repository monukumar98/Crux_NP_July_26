package Lec24;

import Lec23.Stack;

public class DynamicStack extends Stack {

	@Override
	public void push(int item) throws Exception {
		if (isfull()) {
			int[] a = new int[2 * size()];
			for (int i = 0; i < size(); i++) {
				a[i] = arr[i];
			}
			arr = a;
		}
		//
		super.push(item);

	}

}
