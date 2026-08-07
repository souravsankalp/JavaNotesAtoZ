package c01;

public class JavaException05Throws {


	    public static void checkAge(int age )throws Exception 
	    	{

	    		if (age < 18) {

	                  throw new Exception("Invalid age");

	        }
	    		System.out.println("hello world");

	    }

	    public static void main(String[] args) throws Exception 
	    {

				checkAge(17);


	    }

	}


//public static void main(String[] args)
//{
//
//    try {
//		checkAge(15);
//	} catch (Exception e) {
//		// TODO Auto-generated catch block
//		e.printStackTrace();
//	}
//
//}   
//above with try catch example 