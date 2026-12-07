package TwoDArray;

//Write a Java program to find the maximum number from each column of a 2D array.

//Outer loop is used for columns because we have to find the maximum number from each column.
//Inner loop is used to check all the rows of the selected column.

public class Question9 {

	public static void main(String[] args) {

		int a[][] = { { 10, 50, 30, 20 }, { 80, 40, 60, 70 }, { 15, 25, 90, 35 }, { 45, 65, 55, 85 } };

		for (int j = 0; j < a[0].length; j++) {
			{

				int max = a[0][j];

				for (int i = 1; i < a.length; i++) {

					if (a[i][j] > max) {

						max = a[i][j];

					}

				}
				System.out.println(" Maximum number of " + (j + 1) + " column " + max);

			}

		}

	}
}
