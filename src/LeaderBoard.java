/** Program Name: Leaderboard.java
 *  Purpose: A class to record the stats of an ongoing CardGame
 *  @author Xander Warchulski
 *  @version 1.0
 *  @since March 03, 2025
 */

public class LeaderBoard 
{
	private int gameNumber;
	private int userWin;
	private int computerWin;
	private int draw;
	
	/**
	 * Constructs a LeaderBoard to display info
	 */
	public LeaderBoard()
	{
		gameNumber = 1;
		userWin = 0;
		computerWin = 0;
		draw = 0;
	}
	
	/**
	 * Gets the gameNumber
	 * @return int representing the current game number
	 */
	public int getGameNumber() {
		return gameNumber;
	}

	/**
	 * Gets the userWins
	 * @return int representing the number of user wins
	 */
	public int getUserWin() {
		return userWin;
	}

	/**
	 * Gets the computerWins
	 * @return int representing the number of computer wins
	 */
	public int getComputerWin() {
		return computerWin;
	}

	/**
	 * Gets the draws
	 * @return int representing the number of game draws
	 */
	public int getDraw() {
		return draw;
	}

	/**
	 * Sets the gameNumber
	 * @param gameNumber - the gameNumber to set
	 */
	public void setGameNumber(int gameNumber) {
		this.gameNumber = gameNumber;
	}

	/**
	 * Sets the userWins
	 * @param userWin - the userWin to set
	 */
	public void setUserWin(int userWin) {
		this.userWin = userWin;
	}

	/**
	 * Sets the computerWins
	 * @param computerWin - the computerWin to set
	 */
	public void setComputerWin(int computerWin) {
		this.computerWin = computerWin;
	}

	/**
	 * Sets the draws
	 * @param draw - the draw to set
	 */
	public void setDraw(int draw) {
		this.draw = draw;
	}
	
	//Non java-doc comment
	//Overrides java.object's toString() method for better readability and usage
	public String toString()
	{
		return "\n--------------------------------------------------------------------------"
				+ "\nLeader Board Summary" +
				"\n-------------------------------------------------------------------------"
				+ "\nGames Played: " + gameNumber
				+ "\nUser wins: " + userWin
				+ "\nComputer wins: " + computerWin
				+  "\nDraws: " + draw;
	}
}
