/** Program Name: GameOf21.java
 *  Purpose: A class that utilizes the CardGame superclass to help simulate a game of Blackjack/21
 *  @author Xander Warchulski
 *  @version 1.0
 *  @since March 03, 2025
 */

import java.util.Scanner;

public class GameOf21 extends CardGame 
{
	//members of the GameOf21
    private Player user;
    private Player computer;
    private LeaderBoard record;
    private static Scanner input;

    static 
    {
        input = new Scanner(System.in);
    }

    /**
     * Constructs a game of 21
     * @param gameType - the gameType being played
     * @param userName - the name of the Player
     */
    public GameOf21(String gameType, String userName) 
    {
        super(gameType);
        this.user = new Player(userName);
        this.computer = new Player();
        this.record = new LeaderBoard();
    }

    /**
     * Gets the Player's information 
     * @return the Player
     */
    public Player getUser() 
    {
        return user;
    }

    /**
     * Gets the Computer's information
     * @return the Computer
     */
    public Player getComputer() 
    {
        return computer;
    }

    /**
     * Gets the LeaderBoard's information
     * @return the current game's LeaderBoard
     */
    public LeaderBoard getRecord() 
    {
        return record;
    }

    /**
     * Gets the Scanner object's input
     * @return the Scanner object
     */
    public static Scanner getInput() 
    {
        return input;
    }

    /**
     * Sets the Player
     * @param user - the user to set
     */
    public void setUser(Player user) 
    {
        this.user = user;
    }

    /** 
     * Sets the Computer
     * @param computer - the computer to set
     */
    public void setComputer(Player computer) 
    {
        this.computer = computer;
    }

    /**
     * Sets the LeaderBoard for the game
     * @param record - the leaderboard to set
     */
    public void setRecord(LeaderBoard record) 
    {
        this.record = record;
    }

    /**
     * Sets the Scanner's input
     * @param input - the input to set
     */
    public static void setInput(Scanner input) 
    {
        GameOf21.input = input;
    }

    public void startGame() 
    {
    	//Calls the methods the print the title/instructions of the game then subsequently begin the game
        printTitle("Game of 21");
        printInstructions(); 
        playGame();
    }

    protected void printTitle(String gameType) 
    {
        System.out.println(gameType);
    }

    protected void printInstructions() 
    {
        System.out.println("How to play the Game Of 21 (BlackJack)");
        System.out.println("---------------------------------------------------------------------------------------------------");
        System.out.println("The game of 21 is simple. Draw cards in order to accumulate a score closest to 21 without going over."
                + "\nThe computer will also be drawing cards with the goal of exceeding the players score. \nFace cards are equal to 10 and"
                + " aces have a variable value of 1 or 11 based on the card's impact on the score. Good luck!");
        System.out.println();
    }

    protected void playGame() 
    {
        //Deal initial cards
        for (int i = 0; i < 2; i++) 
        {
            if (getDeck().size() < 2) //If the deck lacks enough cards to draw from in a turn, the game ends.
            {
                System.out.println("Not enough cards in the deck to continue the game.");
                playAgain();
                return;
            }
            user.draw(dealCard());
            computer.draw(dealCard());
        }

        //Displays the initial hands
        System.out.println(user.getName() + "'s hand:");
        for (Card c : user.getHand()) 
        {
            System.out.println(c.findFaceValue() + " of " + c.getSuit());
        }
        System.out.println("Total: " + user.totalHand());
        System.out.println();

        System.out.println(computer.getName() + "'s hand:");
        for (Card c : computer.getHand()) 
        {
            System.out.println(c.findFaceValue() + " of " + c.getSuit());
        }
        System.out.println("Total: " + computer.totalHand());
        System.out.println();

        //Boolean values to illustrate whether either Player is standing
        boolean userStands = false;
        boolean computerStands = false;
        
        //A while loop to simulate the game until either player busts, stands or 21 is achieved
        while (user.totalHand() < 21 && computer.totalHand() < 21) 
        {
            // Player's turn (if the user isn't standing)
            if (!userStands) 
            {
                char choice = userDraws(); //Calls the userDraws() method and receives a y/n char
                if (choice == 'y') //If y, the user draws another card. If n, the user stands and withholds the right to continue drawing
                {
                    if (getDeck().isEmpty()) 
                    {
                        System.out.println("No more cards in the deck. Game over.");
                        playAgain();
                        return;
                    }
                    user.draw(dealCard());
                    System.out.println(user.getName() + " draws a card.");
                } 
                else 
                {
                    System.out.println(user.getName() + " stands.");
                    System.out.println();
                    userStands = true;
                }
            }
            
            // Computer's turn (if the computer isn't standing)
            if (!computerStands) 
            {
                if (computer.totalHand() < 17) //if the computer has less than 17, they continue drawing
                {
                    computerDraws();
                } 
                else 
                {
                    System.out.println(computer.getName() + " stands.");
                    System.out.println();
                    computerStands = true;
                }
            }

            //Displays the player's hands after each turn unless they're standing
            if (!userStands) 
            {
                System.out.println(user.getName() + "'s hand:");
                for (Card c : user.getHand()) 
                {
                    System.out.println(c.findFaceValue() + " of " + c.getSuit());
                }
                System.out.println("Total: " + user.totalHand());
                System.out.println();
            }

            if (!computerStands) 
            {
                System.out.println(computer.getName() + "'s hand:");
                for (Card c : computer.getHand()) 
                {
                    System.out.println(c.findFaceValue() + " of " + c.getSuit());
                }
                System.out.println("Total: " + computer.totalHand());
                System.out.println();
            }

            //If either player has busted, the other player wins
            if (user.totalHand() > 21 || computer.totalHand() > 21) 
            {
                break;
            }

            //If both players stand, end the game
            if (userStands && computerStands) 
            {
                break;
            }
        }
        
        //After the game, call the printWinner() and playAgain() methods
        printWinner();
        playAgain();
    }

    /**
     * Method to receive whether or not the user wishes to draw
     * @return char value representing yes/no as to whether the user wishes to continue drawing
     */
    private char userDraws() 
    {
        System.out.println("Do you want to draw another card? (y/n): ");
        return input.next().charAt(0);
    }
    
    /**
     * Method to simulate a Computer's card draw if they're not standing/busted
     */
    private void computerDraws()
    {
    	if (getDeck().isEmpty()) //If the deck is empty, no cards to draw from and game ends
    	{
            System.out.println("No more cards in the deck. Game over.");
            playAgain();
            return;
        }
        computer.draw(dealCard());
        System.out.println(computer.getName() + " draws a card.");
    }

    protected void printWinner() 
    {
        System.out.println("-------------------------------------------------------------");
        System.out.println("Game Of 21 Game #" + record.getGameNumber());
        System.out.println("-------------------------------------------------------------");
        System.out.println(user.getName() + " points: " + user.totalHand());
        System.out.println(computer.getName() + " points: " + computer.totalHand());
        System.out.println("-------------------------------------------------------------");
        
        //Sequence of if/elseif statements to determine who won the current game
        if (user.totalHand() > 21) 
        {
            System.out.println(computer.getName() + " wins!");
            record.setComputerWin(record.getComputerWin() + 1);
        } 
        else if (computer.totalHand() > 21) 
        {
            System.out.println(user.getName() + " wins!");
            record.setUserWin(record.getUserWin() + 1);
        } 
        else if (user.totalHand() > computer.totalHand()) 
        {
            System.out.println(user.getName() + " wins!");
            record.setUserWin(record.getUserWin() + 1);
        } 
        else if (computer.totalHand() > user.totalHand()) 
        {
            System.out.println(computer.getName() + " wins!");
            record.setComputerWin(record.getComputerWin() + 1);
        } 
        else 
        {
            System.out.println("Game is a draw.");
            record.setDraw(record.getDraw() + 1);
        }

        System.out.println("-------------------------------------------------------------");
    }

    protected void playAgain() 
    {
    	//Asks the user if they want to play again. If they enter 'y' and another game can legally start,
    	//the playGame() method is called after clearing the Player's hands
    	//Otherwise, the game ends and a leaderboard is printed
        System.out.println("Do you want to play again? (y/n): ");
        char choice = input.next().charAt(0);
        if (choice == 'y') 
        {
            record.setGameNumber(record.getGameNumber() + 1);
            if (getDeck().size() < 4) 
            { 
                System.out.println("Not enough cards in the deck to start a new game.");
                System.out.println(record.toString());
                System.out.println("Thanks for playing! Bye!");
                return;
            }
            user.emptyHand();
            computer.emptyHand();
            playGame();
        } 
        else 
        {
            System.out.println(record.toString());
            System.out.println("Thanks for playing! Bye!");
        }
    }
}
