/*
 * Evan Matthew Crank
 */
import java.util.Scanner;
public class LabSolution03 {

	
	public static void main(String[] args) {
	Scanner keyboard = new Scanner(System.in);
	System.out.println("Welcome to the Matrix Math Calculator!");	
	
	System.out.println("Please enter the Width of your 1st Matrix");
	int widthm1 = keyboard.nextInt();
	System.out.println("Please enter the Length of your 1st Matrix");
	int lengthm1 = keyboard.nextInt();

	int[][] Matrixone = new int[lengthm1][widthm1];
	for(int i = 0; i < lengthm1; i++)
	{
		for(int j = 0; j < widthm1; j++)//Takes in the input for the first matrix
		{
			System.out.println("Enter the value at " + i + " " + j + ": ");
			Matrixone[i][j] = keyboard.nextInt();
		}
	}
	
	System.out.println("Please enter the Width of your 2nd Matrix");
	int widthm2 = keyboard.nextInt();
	System.out.println("Please enter the Length of your 2nd Matrix");
	int lengthm2 = keyboard.nextInt();

	int[][] Matrixtwo = new int[lengthm2][widthm2];
	for(int i = 0; i < lengthm1; i++)
	{
		for(int j = 0; j < widthm1; j++)//Takes in the input for the second matrix
		{
			System.out.println("Enter the value at " + i + " " + j + ": ");
			Matrixtwo[i][j] = keyboard.nextInt();
		}
	}
	
	if(!(widthm1 == widthm2))//Checks if the width of each matrix is equivalent if not it stops the system.
		{
			System.out.println("That Width is not Congruent");
			System.exit(0);
		}
	if(!(lengthm1 == lengthm2))//Checks if the length of each matrix is equivalent if not it stops the system
		{
			System.out.println("That Length is not Congruent");
			System.exit(0);
		}
		
		System.out.println("Matrix One:");
		for (int i = 0; i < lengthm1; i++)
		{
			for (int j = 0; j < widthm1; j++)
			{
				System.out.print(Matrixone[i][j] + " ");//Prints out the first matrix for the Result
			}
			System.out.println();
		}
	
		System.out.println("Matrix Two:");
		for (int i = 0; i < lengthm2; i++)
		{
			for (int j = 0; j < widthm2; j++)
			{
				System.out.print(Matrixtwo[i][j] + " "); // Prints out the Second Matrix for the Result
			}
			System.out.println();
		}
		
		int[][] result = new int[lengthm1][widthm1];
		
		for (int i = 0; i < lengthm1; i++)
		{
			for (int j = 0; j < widthm1; j++)
			{
				result[i][j] = Matrixone[i][j] + Matrixtwo[i][j];
			}
		}
		
		System.out.println("The Result of Matrix Addition is:");
		for (int i = 0; i < lengthm1; i++)
		{
			for (int j = 0; j < widthm1; j++)
			{
				System.out.print(result[i][j] + " "); // Prints out the result for Matrix Addition
			}
			System.out.println();
		}
	
	

	
	
	}

}
