package f01;

public class JavaGenrics01GenricsClass <T> // T in <> means genric place holder and <T> this is placeholder
{
	//we use encapsulation for this 
	private T data;
	
	public void set(T data)
	{
		this.data =data;
	}
	public T get()
	{
		return data;
	}
}
