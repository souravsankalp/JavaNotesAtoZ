package b01;

public class JavaOOPs06Static {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JavaOOPs06demo jod = new JavaOOPs06demo(23);
		
		JavaOOPs06demo.welcome();
		//jod.welcome();// this will show warning beacuse static has only class scope 
		jod.display();
		
	}

}
