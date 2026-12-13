package Lec24;

import Lec23.Queue;

public class DynamicQueue extends Queue {

	@Override
	public void Enqueue(int item) throws Exception {

		if (isfull()) {
			int[] a = new int[2 * size()];
			for (int i = 0; i < size(); i++) {
				int idx = (front + i) % size();
				a[i] = arr[idx];
			}
			arr = a;
		}
		super.Enqueue(item);

	}

}
