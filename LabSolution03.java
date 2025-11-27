/*
 * Evan Matthew Crank
 */
import java.util.Scanner;
public class LabSolution03 {

	public static void main(String[] args) 
	{
		Scanner keyboard = new Scanner(System.in);
		
		double[] array = new double [11];
		double averagetemp = 0;// sets the average temperature as 0 
		
		System.out.println("Welcome to the Below Average Tempurature System.");
		
		for(int i=1; i < array.length; i++) // Starts the days / inputs at 1 and increases after every input
		{
			System.out.println("Please Enter the Temperature of Day " +i); // labels the day that the person is inputing 
			array[i] = keyboard.nextDouble();
			averagetemp += array[i];
		}
		
		averagetemp = averagetemp / 10; // averages out the temperature from the array values
		System.out.println(averagetemp+ " was the average tempurature for the 10 days");
		System.out.println("The days that were below average were");
		for(int i = 1; i < array.length; i++)
		{
			if (averagetemp > array[i])
			{
				System.out.println("Day "+i+ " with " +array[i]); // prints out the days that are lower than the average
			}
		}
	}

}
