package TwoDArray;

//Write a Java program to calculate the subtraction of all elements in each row separately.

//Declare sub inside the outer loop to subtract each row separately.

public class Question6 {

	public static void main(String[] args) {

		int a[][] = { { 50, 10, 5, 2 }, { 80, 20, 10, 5 }, { 100, 30, 20, 10 }, { 60, 15, 5, 2 } };

		for (int i = 0; i < a.length; i++) {

			int sub = a[i][0];

			for (int j = 1; j < a[i].length; j++) {

				sub -= a[i][j];

			}
			 System.out.println("Sub of " + (i+1) + " row = " + sub );

		}

	}

}
