package Lec22;

public class Student_Client {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Hey");
		Student s = new Student();
		System.out.println(s);
		s.name="Kaju";
		s.age=22;
		System.out.println(s.name);
		System.out.println(s.age);
		
		Student s1 = new Student();
		s1.name="Raju";
		s1.age=28;
		System.out.println(s1.name);
		System.out.println(s1.age);
		s.Intro_yourSelf();
		s1.Intro_yourSelf();
		s.SayHey("Kamlesh");
		Student.Mentor_Name();

	}

}
