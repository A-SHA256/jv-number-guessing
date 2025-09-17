import java.util.InputMismatchException;
import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Random r = new Random();
        int numToGuess = r.nextInt(100) + 1;

        String message;
        int userGuess;

        Guesser guess = new Guesser();
        GetInput input = new GetInput();

        while (true)
        {
            userGuess = input.getInt();
            message = guess.checker(userGuess, numToGuess);
            System.out.println(message);
            if (message.equals("Correct!"))
            {
                break;
            }

        }
    }
}