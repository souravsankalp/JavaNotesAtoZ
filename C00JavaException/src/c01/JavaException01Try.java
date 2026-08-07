package c01;

public class JavaException01Try {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int m =10;
		int n =0;
		int ans=0;
		try {
			ans = m/n;
			
			
		} catch (ArithmeticException e)
		{
			System.out.println("exception division by zero");
		}
		System.out.println(ans);
	}
 
}
