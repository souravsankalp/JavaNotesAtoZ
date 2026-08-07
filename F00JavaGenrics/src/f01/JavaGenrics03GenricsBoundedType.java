package f01;

//Sometimes, you may want to restrict the types used in generics. For example, if a method should only work with numbers, you can use a bounded type like <T extends Number> to allow only Number and its subclasses.
//
//If you don’t want to make the entire class generic, you can define generic methods instead.
//Constructors, being special types of methods, can also use generic type parameters.
//Sometimes, you may want to allow only types that implement the Comparable interface (e.g., when comparing two objects).
//To do this, you use bounded types like <T extends Comparable <T>>.
//If a non-Comparable type is passed, the compiler throws a compile-time error, ensuring safe and correct usage.

public class JavaGenrics03GenricsBoundedType {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
