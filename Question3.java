package TwoDArray;

 // calculate sum of all elements.

//Declare sum outside the loop to get total sum of all elements.


public class Question3 {

	public static void main(String[] args) {

		int marks[][] = { { 45, 56, 34, 56 }, { 56, 87, 65, 32 }, { 65, 43, 78, 67 } };

		int sum = 0;

		for (int i = 0; i < marks.length; i++) {

			for (int j = 0; j < marks[i].length; j++) {

				sum += marks[i][j];
			}

		}
		System.out.println(sum);

	}

}
