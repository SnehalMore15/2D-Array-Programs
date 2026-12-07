package TwoDArray;

//Program: Sum of Each Column

//Outer loop is used for columns because we have to find the sum of each column.
//Inner loop is used to add all the numbers from the selected column.

public class Question11 {

	public static void main(String[] args) {

		int a[][] = { { 10, 50, 30, 20 }, { 80, 40, 60, 70 }, { 15, 25, 90, 35 }, { 45, 65, 55, 85 } };

		for (int j = 0; j < a[0].length; j++) {

			int sum = 0;

			for (int i = 0; i < a.length; i++) {
				sum = sum + a[i][j];
			}

			System.out.println("Sum of " + (j + 1) + " column = " + sum);
		}
	}

}
