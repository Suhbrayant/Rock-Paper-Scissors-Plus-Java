import java.util.Random;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        Screen screen = new Screen();
        Match match = new Match();

        screen.showWelcome();

        boolean exitRequested = false;

        //keep playing until 3 wins
    while (!match.isOver() && !exitRequested) {
        screen.showMenu();
        System.out.println("Your choice: ");
        String input = scanner.nextLine().trim();

        Move playerMove = null; // staz null if the choice is not a move

        switch (input) {
            case "1":
                playerMove = new Rock();
                break;
            case "2":
                playerMove = new Paper();
                break;
            case "3":
                playerMove = new Scissors();
                break;
            case "4":
                playerMove = new Water();
                break;
            case "5":
                playerMove = new Fire();
                break;
            case "0":
                exitRequested = true;
                break;
            default:
                System.out.println("Invalid choice. Please enter a number from 0 - 5");
                break;
        }
        if (plazerMove != null){
            Move computerMove = pickComputerMove(random);
            int result = match.recordRound(playerMove, computerMove);
            screen.showRound(match, playerMove, computerMove, result);
        }
    }

    }
}