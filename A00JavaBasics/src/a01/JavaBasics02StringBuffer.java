package a01;

public class JavaBasics02StringBuffer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String test="world";
		StringBuilder builder = new StringBuilder(test);
		
	
		String s ="hi ";
		s=s+builder;
		
		System.out.println("s :- "+s);
		
		String j=s+test;
		System.out.println("j :- "+j);
		
		String str = new String("hi ");
		str= str+ str;
		System.out.println(str);
//		When you compile your code, the Java compiler looks at a line like String j = s + test;
//		and automatically transforms it behind the scenes into something like this:
		
		String q = new StringBuilder().append(s).append(test).toString();
		System.out.println("q :- "+q);
	}

}
