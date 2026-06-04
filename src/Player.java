/** Program Name: Player.java
 *  Purpose: To provide a template for the Player object to be used and instantiated by other classes
 *  @author Xander Warchulski
 *  @version 1.0
 *  @since March 03, 2025
 */

import java.util.ArrayList;

public class Player 
{
	private String name;
	private ArrayList<Card> hand;
	
	/**
	 * Constructs a new Player object
	 */
	public Player()
	{
		name = "Computer";
		hand = new ArrayList<Card>();
	}
	
	/**
	 * Constructs a new Player object
	 * @param name - the value to initialize name
	 */
	public Player(String name)
	{
		this.name = name;
		hand = new ArrayList<Card>();
	}

	/**
	 * Gets the name of the Player
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Gets the hand of cards of the Player
	 * @return the hand of cards
	 */
	public ArrayList<Card> getHand() {
		return hand;
	}

	/**
	 * Sets the name of the Player
	 * @param name - the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * Sets the hand of cards of the Player
	 * @param hand - the hand of cards to set
	 */
	public void setHand(ArrayList<Card> hand) {
		this.hand = hand;
	}
	
	/**
	 * Draws a Card object into the Player's hand
	 * @param c - the Card being drawn
	 */
	public void draw (Card c)
	{
		this.hand.add(c);
	}
	
	/**
	 * The total point value of the Player's hand
	 * @return int value representing the Player's total points
	 */
	public int totalHand()
	{
		int total = 0;
		//For loop that calculates the value of all cards added together
		for(Card c : hand)
		{
			int currentValue = c.findCardValue();
			
			if (currentValue == 1) //If 1(Ace) is found, true value is calculated
			{
				currentValue = findAceValue(total); 
			}
			
			total += currentValue;
		}
		
		return total;
	}
	
	/**
	 * Helper method to determine the value of Aces
	 * @param total - the value of the Player's cards
	 * @return int representing the value of the Ace
	 */
	private int findAceValue(int total) 
	{
		//if the passed total plus the higher bound of an ace would
		//exceed 21, it instead returns 1. Otherwise it returns 11
	    return (total + 11 <= 21) ? 11 : 1; 
	}
	
	/**
	 * Method to empty the Player's hand of cards
	 */
	public void emptyHand()
	{
		this.hand.removeAll(hand);
	}
	
	//Non java-doc comment
	//Method to overwrite java.object's toString() method for better readability and usage
	public String toString()
	{
		String handVisualised = null;
		for (Card c : hand)
		{
			handVisualised += c.toString();
		}
		return handVisualised;
	}
}
