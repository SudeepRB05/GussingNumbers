import java.util.Random;
import java.util.Scanner;

public class NumberGussingGame{

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int secret = random.nextInt(10)+1;

         System.out.print("Guess a number (1-10): ");

        System.out.println("Enter a number: ");
        int guess = scanner.nextInt();

        if(guess == secret){
            System.out.println("You guessed it right");
        }

        else{
            System.out.println("Wrong the secret number is "+ secret);

            scanner.close();
        }
    }
}
