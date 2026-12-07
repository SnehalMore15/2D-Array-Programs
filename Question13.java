package TwoDArray;

// Write a Java program to find the largest element in a 2D array.

//First we take the first element as maximum.
//Outer loop is used to access each row of the array.
//Inner loop is used to check all elements in each row.
//If any element is greater than max, we update max.

public class Question13 {

	public static void main(String[] args) {

		int a[][] = { { 10, 50, 30, 20 }, { 80, 40, 60, 70 }, { 15, 25, 90, 35 }, { 45, 65, 55, 85 } };

		int max = a[0][0];

		for (int i = 0; i < a.length; i++) {

			for (int j = 0; j < a[i].length; j++) {

				if (a[i][j] > max) {
					max = a[i][j];
				}
			}
		}

		System.out.println("Largest element in array = " + max);

	}

}
