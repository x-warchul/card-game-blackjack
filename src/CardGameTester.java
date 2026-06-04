/** Program Name: CardGameTester.java
 *  Purpose: A class to test objects that are of/associate with the CardGame class
 *  @author Xander Warchulski
 *  @version 1.0
 *  @since March 03, 2025
 */
import java.util.Scanner;

public class CardGameTester 
{

	public static void main(String[] args) 
	{
		//initialize user input
		Scanner input = new Scanner(System.in);
		String userinput;
		
		//Simple print-out of information that gets user name
		System.out.println("Welcome to the CardGame application!");
		System.out.println("--------------------------------------------------------------");
		System.out.print("Enter your name: ");
		userinput = input.next();
		System.out.println("--------------------------------------------------------------");
		
		//Initializes a GameOf21 object (CardGame is an abstract superclass and cannot implicitly be initialized)
		GameOf21 cg = new GameOf21("Game Of 21", userinput);
		//Tests the startGame() method of GameOf21 which then tests other methods of the class
		cg.startGame();
		input.close();
	}

	
}
