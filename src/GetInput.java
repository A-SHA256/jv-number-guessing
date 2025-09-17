import java.util.InputMismatchException;
import java.util.Scanner;
public class GetInput {
    private final Scanner scanner = new Scanner(System.in);
    public int getInt() {
        int guess;
        while(true)
        {
            System.out.print("Enter your guess: ");
            if(!scanner.hasNextInt())
            {
                System.out.println("Invalid input");
                scanner.next();
                continue;
            }
            guess = scanner.nextInt();
            break;
        }
        return guess;
    }
}
