package grooming.code;

public class FibonacciSeries {
	
	static void fib(int n,int count,int a,int b) {
		if(count>n)return;
		System.out.println(a);
		fib(n, ++count, b,a+b);
	}

	public static void main(String[] args) {
		fib(10, 0, 0, 1);

	}

}
