package b01;

public class JavaOOPs01Class {

	int age ;
	String name ;
	String email ;
	public JavaOOPs01Class(int age,String name,String email)
	{
		this.age=age;
		this.name=name;
		this.email=email;
	}
	
	
	public void details()
	{
		System.out.println(age+"\n"+name+"\n"+email);
	}
}
