import java.awt.print.Paper;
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
      if (exitRequested) {
          System.out.println("You left the match early");
          if (match.getRoundNumber() > 0) {
              screen.showSummary(match, "Match Ended Early");
          }
      } else if (match.playerWonMatch()) {
          screen.showSummary(match, "You Win");
      } else {
          screen.showSummary(match, "Computer wins")
      }

        System.out.println("Thanks for playing");
      scanner.close();
    }

    //random choice by the computer
    private static Move pickComputerMove(Random random) {
        int number = random.nextInt(5);
        switch (number){
            case 0:
                return new Rock();
            case 1:
                return new Paper();
            case 2:
                return new Scissors();
            case 3:
                return new Fire();
            default:
                return new Water();
        }
    }
}