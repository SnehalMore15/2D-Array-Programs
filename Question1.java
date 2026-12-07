package TwoDArray;

public class Question1 {

	public static void main(String[] args) {

		char arr[][] = { { 'a', 'b', 'c' }, { 'i', 'j', 'k' }, { 'x', 'y', 'z' } };

		for (int i = 0; i < arr.length; i++) {

			for (int j = 0; j < arr.length; j++) {

				System.out.print(arr[i][j] + " ");

			}

			System.out.println();

		}

	}

}

