/** Program Name: CardGame.java
 *  Purpose: An abstract class in which other card games derive from and must implement methods of
 *  @author Xander Warchulski
 *  @version 1.0
 *  @since March 03, 2025
 */

import java.util.ArrayList;
import java.util.Random;

public abstract class CardGame 
{
	private String gameType;
	private ArrayList<Card> deck;
	
	/**
	 * Constructs a new CardGame object
	 * @param gameType - the card game being played
	 */
	public CardGame(String gameType)
	{
		this.gameType = gameType;
		populateDeck();
	}

	/**
	 * Gets the gameType
	 * @return String representation of the card game's type
	 */
	public String getGameType() {
		return gameType;
	}

	/**
	 * Sets the gameType
	 * @param gameType - sets the name of the game being played
	 */
	public void setGameType(String gameType) {
		this.gameType = gameType;
	}

	/**
	 * Gets a deck of Playing Cards
	 * @return ArrayList of Cards representing the deck
	 */
	public ArrayList<Card> getDeck() {
		return deck;
	}
	
	/**
	 * Method to populate a deck with 52 playing cards
	 */
	private void populateDeck()
	{
		deck = new ArrayList<>();
		String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
		//For loop to create cards for every suit above, between the ranks of 1-to-King
		for(String suit : suits)
		{
			for (int rank = 1; rank <= 13; rank++)
			{
				deck.add(new Card(suit, rank));
			}
		}
		shuffle();
	}
	
	/**
	 * Helper method to shuffle a deck of cards when called upon
	 */
	private void shuffle() 
	{
	    Random rand = new Random(); 
	    //Use fisher-yates algorithm to randomize cards in the deck
	    for (int i = deck.size() - 1; i > 0; i--) 
	    {
	        int j = rand.nextInt(i + 1);
	        Card temp = deck.get(i);
	        deck.set(i, deck.get(j));
	        deck.set(j, temp);
	    }
	}
	
	/**
	 * Method to deal a Card and remove it from the deck
	 * @return a Card being transfered from the deck to another container
	 */
	public Card dealCard()
	{
		return deck.remove(0);
	}
	
	//Provide abstract method headers to be implemented by GameOf21
	
	/**
     * Method to start the game
     */
	public abstract void startGame();
	
	  /**
     * Method to print the title of the game
     * @param gameType - the type of the game
     */
	protected abstract void printTitle(String gameType);
	
	/**
     * Method to print the instructions of the game
     */
	protected abstract void printInstructions();
	
	 /**
     * Method to simulate a single game of child class' choice
     */
	protected abstract void playGame();
	
	 /**
     * Method to print out the Game's winner while adjusting the leaderboard and it's values
     */
	protected abstract void printWinner();
	
    /**
     * Method to determine whether another round of child class' game is to be started
     */
	protected abstract void playAgain();
}
