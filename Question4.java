package TwoDArray;

// calculate sub of all elements.

//Declare sub outside the loop to subtract all elements.

public class Question4 {

	public static void main(String[] args) {

		int a[][] = { { 10, 20 }, { 30, 40 } };

		int sub = 0;

		for (int i = 0; i < a.length; i++) {

			for (int j = 0; j < a.length; j++) {

				sub -= a[i][j];

			}
		}

		System.out.println(sub);

	}

}
