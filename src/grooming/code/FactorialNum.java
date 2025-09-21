package grooming.code;

public class FactorialNum {
	
	static int fact(int n) {
		if(n==1) return 1;
		return n*fact(n-1);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int factorial=fact(5);
		System.out.println(factorial);

	}

}
