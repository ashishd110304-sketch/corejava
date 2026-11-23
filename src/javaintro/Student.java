package javaintro;

public class Student {
	 void hello() {
		 System.out.println("main method ended");
	 }
	@Override
	protected void finalize() throws Throwable {
		System.out.println("collected");
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Student st = new Student();
		Student st1 = new Student();
		Student st2 = new Student();

		System.out.println(st);
		System.out.println(st1);
		System.out.println(st2);

		st = null; // nullifing 
		st1=st2;  // re signing  the object
		new Student().hello(); // Anonimous

		System.gc();

	}

}
