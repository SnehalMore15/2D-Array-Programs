package TwoDArray;

//Write a Java program to find the minimum number from each row of a 2D array.

public class Question8 {

	public static void main(String[] args) {

		int a[][] = { { 10, 50, 30, 20 }, { 80, 40, 60, 70 }, { 15, 25, 90, 35 }, { 45, 65, 55, 85 } };

		for (int i = 0; i < a.length; i++) {

			int min = a[i][0];

			for (int j = 1; j < a[i].length; j++) {

				if (a[i][j] < min) {

					min = a[i][j];

				}

			}
			System.out.println("Minimum number of " + (i + 1) + " row " + min);

		}

	}

}
