package grooming.code;

public class SumofdigitsUsingRecursion {
	static int sum(int num) {
		if(num<=9)return num;
	return num%10+sum(num/10);
		
	}
	
	static int mul(int num) {
		if(num<=9)return num;
	return num%10*sum(num/10);
		
	}

	public static void main(String[] args) {
		System.out.println(sum(123));
		System.out.println(mul(123));

	}

}
