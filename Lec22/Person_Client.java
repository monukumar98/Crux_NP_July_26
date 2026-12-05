package Lec22;

public class Person_Client {

	public static void main(String[] args) {// throws Exception {
		// TODO Auto-generated method stub
		Person p = new Person("Vinod", 32);
//		System.out.println(p.name);
//		System.out.println(p.age);
		Person p1 = new Person("Rinki", 28);
		p1.setAge(-9);
		System.out.println(p1.getAge());
//		p1.name="Rinku";

	}

}
