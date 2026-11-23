package javaintro;

public class Cricketer {
	//static variables
  static int country_id =91;
  static String country_name ="India";
  
  // instance variables
   int jersey_no= 7;
   String jersey_name="dhoni";
   
  
	public static void main(String[] args) {
		System.out.println("welcome to Indian cricket team");
		// respresentation of static data
		System.out.println("Country ID:"+ country_id);
		System.out.println("Countery name:"+ country_name);
		
		Cricketer c1 =new Cricketer();
		c1.jersey_no=7;
		c1.jersey_name="mahendra singh Dhoni";

		
		System.out.println(c1.jersey_no);
		System.out.println(c1.jersey_name);
		System.out.println("Country ID:"+ country_id);
		System.out.println("Countery name:"+ country_name);
		
		
		Cricketer c2 =new Cricketer();
		c2.jersey_no=1;
		c2.jersey_name="kl rahul";
		 System.out.println(c2.jersey_no);
		 System.out.println(c2.jersey_name);
			System.out.println("Country ID:"+ country_id);
			System.out.println("Country name:"+ country_name);
			
			Cricketer c3 =new Crricketer();
			country_id=92;
			country_mame="Bharath";
			System.out.println("")


	}

}
