package b01;

public class JavaOOPs09Polymorphism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		JavaOOPs09Payment p1 =new JavaOOPs09UPI();
		JavaOOPs09Payment p2 =new JavaOOPs09Cash();
		
		p1.display();
		p2.display();
	}

}
