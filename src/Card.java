/** Program Name: Card.java
 *  Purpose: To provide a template for the Card object to be used and instantiated by other classes
 *  @author Xander Warchulski
 *  @version 1.0
 *  @since March 03, 2025
 */

public class Card 
{
	private String suit;
	private int rank;
	
	
	/**
	 * Constructs a new Card object
	 */
	public Card()
	{
		suit = null;
		rank = 0;
	}
	
	/**
	 * Constructs a new Card object
	 * @param suit - the value to initialize suit
	 */
	public Card(String suit)
	{
		this.suit = suit;
		rank = 1;
	}
	
	
	/**
	 * Constructs a new Card object
	 * @param suit - the value to initialize suit
	 * @param rank - the value to initialize rank
	 */
	public Card(String suit, int rank)
	{
		this.suit = suit;
		this.rank = rank;
	}
	
	/**
	 * Gets the suit of this object
	 * @return the suit
	 */
	public String getSuit() 
	{
		return suit;
	}

	/**
	 * Gets the rank of this object
	 * @return the rank
	 */
	public int getRank() 
	{
		return rank;
	}

	/**
	 * Sets the suit of this object
	 * @param suit the suit to set
	 */
	public void setSuit(String suit) 
	{
		this.suit = suit;
	}

	/**
	 * Sets the rank of this object
	 * @param rank the rank to set
	 */
	public void setRank(int rank) 
	{
		this.rank = rank;
	}
	
	/**
	 * Checks if two cards share the same suit
	 * @param c - the Card to check against
	 * @return boolean (true if suits match, false otherwise)
	 */
	public boolean isSameSuit(Card c)
	{
		return this.suit.equals(c.suit);
	}
	
	/**
	 * Figures out the Face value of the card
	 * @return String value representing the card's "face"
	 */
	public String findFaceValue()
	{
		String theFaceValue = null;
		String[] faceValues = {"None", "Ace", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Jack", "Queen", "King"};
		for (int i = 0; i < faceValues.length; i++)
		{
			if (this.rank == i)
			{
				theFaceValue = faceValues[i];
			}
		}
			return theFaceValue;
	}
	
	/**
	 * Figures out the point value of the card
	 * @return int value representing the card's point value
	 */
	public int findCardValue()
	{
		String cardInput = this.findFaceValue();
		int cardValue = 0;
		String[] faceValues = {"None", "Ace", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Jack", "Queen", "King"};
		for (int i = 0; i < faceValues.length; i++)
		{
			if (cardInput == faceValues[i])
			{
				cardValue = i;
			}
		}
		if (cardValue > 10)
		{
			cardValue = 10;
		}
		return cardValue;
	}
	
	/**
	 * Decides if a card's point value is greater than another
	 * @param c - the Card to check against
	 * @return boolean (true if greater than Card c, false otherwise)
	 */
	public boolean isGreaterThan(Card c)
	{
		return this.rank > c.rank;
	}
	
	/**
	 * Checks two cards for absolute equality
	 * @param c - the Card to check against
	 * @return boolean (true if the cards are equal in suit and value, false otherwise)
	 */
	public boolean equals(Card c)
	{
		return this.findCardValue() == c.findCardValue() && this.suit.equals(c.suit);
	}
	
	//Non-javadoc comment
	//Overrides java.object's toString method for readability
	public String toString()
	{
		return "Card value: " + this.findCardValue() + "\nCard suit: " + this.suit;
	}
}
