package c01;

public class JavaException04Throw {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		int age = 15;//this is the main issue 

		try {

		      if (age < 18) {

		         throw new RuntimeException("Age must be 18 or above");

		}

		     System.out.println("You are eligible");

		} catch (RuntimeException e) {

		     System.out.println("Error: " + e.getMessage());

		}
        System.out.println("Program completed");


	}

}
