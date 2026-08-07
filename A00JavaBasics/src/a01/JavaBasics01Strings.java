package a01;

public class JavaBasics01Strings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String a = "hello";
		String b = "hello";
		String c = new String("hello");
		
		System.out.println(a==b); //literal way of comparison
		System.out.println(a==c);  // false because diffrent object
		System.out.println(b.equals(c)); // compare both content 
	}

}
