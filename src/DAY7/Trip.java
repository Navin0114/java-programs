package DAY7;
public class Trip {
	String Location;
	String Food;
	int Price;
	
	public static void main(String[] args) {
		
	Trip t1=new Trip();;
	t1.Location="sivagangai";
	t1.Food="leafparrotta";
	t1.Price=100;
	System.out.println(t1.Location);
	System.out.println(t1.Food);
	System.out.println(t1.Price);
	System.out.println(" ");

	Trip t2=new Trip();;
	t2.Location="Madurai";
	t2.Food="Parotta";
	t2.Price=70;
	System.out.println(t2.Location);
	System.out.println(t2.Food);
	System.out.println(t2.Price);
	System.out.println("");
	
	Trip t3=new Trip();;
	t3.Location="Rameshwaram";
	t3.Food="Fishbiriyani";
	t3.Price=120;
	System.out.println(t2.Location);
	System.out.println(t2.Food);
	System.out.println(t2.Price);
	System.out.println("");
	}

}