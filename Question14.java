package TwoDArray;

// Find Smallest Element in 2D Array

//First we take the first element as minimum.
//Outer loop is used to access each row of the array.
//Inner loop is used to check all elements in each row.
//If any element is smaller than min, we update min.

public class Question14 {

	public static void main(String[] args) {

		int a[][] = { { 10, 50, 30, 20 }, { 80, 40, 60, 70 }, { 15, 25, 90, 35 }, { 45, 65, 55, 85 } };

		int min = a[0][0];

		for (int i = 0; i < a.length; i++) {

			for (int j = 0; j < a[i].length; j++) {

				if (a[i][j] < min) {
					min = a[i][j];
				}
			}
		}

		System.out.println("Smallest element in array = " + min);

	}

}
