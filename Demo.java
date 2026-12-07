package TwoDArray;

public class Demo {
	public static void main(String[] args) {
		int marks[][] = { { 45, 56, 34 }, { 56, 87, 65 }, { 65, 43, 78 } };

//		System.out.println(marks.length-1);

		for (int i = 0; i < marks.length; i++) {
//			System.out.println(marks[i]);
			for (int j = 0; j < marks.length; j++) {
				System.out.print(marks[i][j] + " ");

			}
			System.out.println();
		}

	}

}
