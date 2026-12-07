package TwoDArray;

//Sum of Each Row in 2D Array

//Declare sum inside the outer loop to get separate sum of each row.

public class Question5 {

	public static void main(String[] args) {

		int a[][] = { { 10, 20, 30, 40 }, { 15, 25, 35, 45 }, { 50, 60, 70, 80 }, { 5, 10, 15, 20 } };

		for (int i = 0; i < a.length; i++) {

			int sum = 0;

			for (int j = 0; j < a[i].length; j++) {

				sum += a[i][j];

			}
			System.out.println("sum of " + (i + 1) + " row = " + sum);

		}

	}

}
