package h1;

public class H1_main {

	public static void main(String[] args) {
		int[] myArray = {3,5,17,18,27};
		System.out.println("Vorher: ");
		for (int vorher : myArray) {
			System.out.print(vorher + " ");
		}
		for (int i = 0; i < myArray.length / 2; i++) {
			
			int a = myArray[i];
			myArray[i] = myArray[myArray.length - 1 - i];
			myArray[myArray.length - 1 - i] = a;
		}
		System.out.println("");
		System.out.println("Nachher: ");
		
		for (int nachher : myArray) {
			System.out.print(nachher + " ");
		}
	}

}
