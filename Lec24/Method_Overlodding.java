package Lec24;

public class Method_Overlodding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(add(2, 8));
		System.out.println(add(2, 8, 9));
		System.out.println(add(2, 5.9));

	}

	public static int add(int a, int b) {
		return a + b;
	}

	public static int add(int a, int b, int c) {
		return a + b + c;
	}

	public static int add(int a, double b) {
		return (int) (a + b);
	}

}


