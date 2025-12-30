package Exception;

class InvalidException extends Exception{
	  InvalidAgeException(String message){
		super(message);
	}
	
}

/*
 * class AgeCustomeException{ static void checkAge(int age) throws
 * InvalidAgeException { if(age<18) { throw new InvalidException("Invalid Age");
 * }else { System.out.println("you are eleigible to vote "); } } }
 */
public class CustomeException {
	static void checkAge(int age) throws InvalidAgeException {
		if(age<18) {
			throw new InvalidAgeException("Invalid Age");
		}else {
			System.out.println("you are eleigible to vote ");
		}
	}

	public static void main(String[] args) {
		try {
			checkAge(16);
		}catch(InvalidAgeException e) {
			System.out.println("Exception handled: "+e.getMessage());
		}
		
	}
	

}
