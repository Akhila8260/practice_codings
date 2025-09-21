package grooming.code;
//write a java program using recursion to find n natural number
public class Recursion {
	static void printNaturalNumber(int n) {
		System.out.print(" "+ n);
		n--;
		if(n==0) return;
		printNaturalNumber(n);
	}
	public static void main(String[] args) {
		printNaturalNumber(30);

	}

}
