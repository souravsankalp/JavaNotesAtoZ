package b01;

public class JavaOOPs07Final {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		final int  a =10;
		
		JavaOOPs07Employee joe = new JavaOOPs07Employee(21);
		JavaOOPs07Employee joe1 = new JavaOOPs07Employee(27);
		
		joe.display();
		
		
		
		System.out.println("hello world :- "+a);
		//a=a*10; this will show error 
		System.out.println(a);
		joe1.display();
		
	}

}
