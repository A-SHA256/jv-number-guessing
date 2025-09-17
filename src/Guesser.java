public class Guesser {
    public String checker(int userNum, int numToGuess) {
        String message;
        if (userNum < 1 || userNum > 100)
        {
            message = "Invalid range";
        }
        else if(userNum == numToGuess)
        {
            message = "Correct!";
        }
        else if(userNum < numToGuess)
        {
            message = "Too low!";
        }
        else
        {
            message = "Too high!";
        }
        return message;
    }
}
