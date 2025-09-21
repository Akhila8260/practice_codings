package grooming.code;

public class Recursion_reversenumber {
	static void m1(int n) {
		System.out.print(" "+n);
		if(n>3)return;
		m1(n+1);
		System.out.print(" "+n);
		
	}

	public static void main(String[] args) {
		m1(1);

	}

}
