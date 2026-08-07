package c01;

public class JavaException08CustomException {

	public static void checkAge(int age) throws JavaException08InvalidAgeException {

        if (age < 18) {

            throw new JavaException08InvalidAgeException("Age must be 18 or above" );

        }

        System.out.println("Valid age");

    }

    public static void main(String[] args) {

        try {

            checkAge(17);

        } catch (JavaException08InvalidAgeException e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );

        }

    }
}
