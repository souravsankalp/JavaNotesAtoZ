package c01;

public class JavaException03Finally {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] myArray= {1,2,3};
		try
		{
			System.out.println(myArray[10]);
		}
		catch (ArrayIndexOutOfBoundsException e)
		{
			System.out.println("this array is index out of bound");
		}
		finally  {
			System.out.println("this block always excute");
			System.out.println(myArray);
		}
	}

}
