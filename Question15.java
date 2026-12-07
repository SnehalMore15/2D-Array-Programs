package TwoDArray;

//Count Even and Odd Numbers in 2D Array

public class Question15 {

	public static void main(String[] args) {

		int a[][] = { { 10, 15, 20 }, { 25, 30, 35 }, { 40, 45, 50 } };

		int even = 0;
		int odd = 0;

		for (int i = 0; i < a.length; i++) {

			for (int j = 0; j < a[i].length; j++) {

				if (a[i][j] % 2 == 0) {
					even++;
				} else {
					odd++;
				}
			}
		}

		System.out.println("Even numbers = " + even);
		System.out.println("Odd numbers = " + odd);

	}

}
