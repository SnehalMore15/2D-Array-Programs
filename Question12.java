package TwoDArray;

//Question: Write a Java program to find subtraction of each column in a 2D array.

public class Question12 {

	public static void main(String[] args) {

		int a[][] = { { 50, 10, 5, 2 }, { 80, 20, 10, 5 }, { 100, 30, 20, 10 }, { 60, 15, 5, 2 } };

		for (int j = 0; j < a[0].length; j++) {

			int sub = a[0][j];

			for (int i = 1; i < a.length; i++) {
				sub = sub - a[i][j];
			}

			System.out.println("Subtraction of " + (j + 1) + " column = " + sub);
		}

	}

}
