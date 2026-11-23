package javaintro;

public class TestDemo2 {

	 // first static block
	 static {
		 System.out.println("Main method started from TestDemo1");
	 }
		 
     // main method
	public static void main(String[] args) {
		System.out.println("Good morning have a nice day");
	}
		
		// second static block
		static {
			System.out.println("Main method started from TestDemo2");
		}

}


