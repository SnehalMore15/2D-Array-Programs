package TwoDArray;

//Question: Find Minimum Element in Each Column


//Outer loop is used for columns because we have to find the minimum number from each column.
//Inner loop is used to check all the rows of the selected column.

public class Question10 {

	public static void main(String[] args) {

		int a[][] = { { 10, 50, 30, 20 }, { 80, 40, 60, 70 }, { 15, 25, 90, 35 }, { 45, 65, 55, 85 } };

		for (int j = 0; j < a[0].length; j++) {
			{

				int min = a[0][j];

				for (int i = 1; i < a.length; i++) {

					if (a[i][j] < min) {

						min = a[i][j];

					}

				}
				System.out.println(" Minimum number of " + (j + 1) + " column " + min);

			}

		}
	}

}
