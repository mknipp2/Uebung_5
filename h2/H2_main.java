package h2;

public class H2_main {

	public static void main(String[] args) {
		int n = 834567;
		int digits = 3;
		int[ ] a;
		a = new int [9]; // automatisch 0
		
		if (n == 0) {
			digits = 1;
		}else {
			int temp = n;
			while (temp > 0) {
				digits++;
				temp /=10;
			}
		}
         
		int index = 8;
		int temp = n;
		
		if (n == 0) {
			a[index] = 0;
		}else {
			while (temp > 0 && index >= 0) {
				a[index] = temp % 10;
				temp /= 10;
				index--;
			}
		}
        System.out.println("n = " + n);
        System.out.println("digits = " + digits);
    
        System.out.print("a = [");
        for (int i = 0; i < a.length; i++) {
        	System.out.print(a[i]);
        	if (i < a.length - 1)
        		System.out.print(", ");
        }
        System.out.print("]");
	}   
}
	
