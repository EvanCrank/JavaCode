/*
 * Evan Crank
 */
import java.util.Scanner;
public class LetsMakeADecision 
{
	public static final String BOX1 = "ET";
	public static final String BOX2 = "Floppy Disk";
	public static final String BOX3 = "New CPU";
	public static void main(String[] args)
	
	{
		Scanner keyboard = new Scanner(System.in);
		String c1Prize = "nothing";
		String c2Prize = "nothing";
		
		System.out.println("Welcome to Lets Make A Decision!\n"
				+ "Conestant 1, Will you Choose \"box1\" \"box2\" \"box3\"");
		
		String answer = keyboard.nextLine();
		
		if(answer.equalsIgnoreCase("box1"))
		{
			c1Prize = BOX1;
			System.out.println("Contestant 2, will you choose \"box2\" or \"box3\"");
			answer = keyboard.nextLine();
			if(answer.equalsIgnoreCase("box2"))
			{
				c2Prize = BOX2;
			}
			else if(answer.equalsIgnoreCase("box3"))
			{
				c2Prize = BOX3;
			}
			else 
			{
				System.out.println("YOU GET NOTHING");
			}
		}
		else if (answer.equalsIgnoreCase("box2"));
		{
			c1Prize = BOX2;
			System.out.println("Contestant 2, will you choose \"box1\" or \"box3\"");
		}

	}

}
