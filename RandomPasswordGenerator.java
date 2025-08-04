import java.util.Scanner;
import java.util.Random;


public class RandomPasswordGenerator
{
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";
    private static final String SYMBOLS = "!@$%^&*()+-_=?";
    private static final String ALL_CHARACTERS = UPPERCASE + LOWERCASE + DIGITS + SYMBOLS;
	public static void main(String[] args) {
	    Scanner scanner = new Scanner(System.in);
	    Random random = new Random();
	    
	    System.out.println("Welcome to Random Password Generator!");
	    System.out.println("Enter the required length of the password: ");
	    int length = scanner.nextInt();
	    int i;
	    StringBuilder password = new StringBuilder();
	    for(i=0 ; i<length ; i++){
	        int index = random.nextInt(ALL_CHARACTERS.length());
	        password.append(ALL_CHARACTERS.charAt(index));
	    }
	    
	    System.out.println("Generated password: "+ password);
	    scanner.close();

	}
}
