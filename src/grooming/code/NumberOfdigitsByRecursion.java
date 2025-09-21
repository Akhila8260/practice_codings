package grooming.code;

public class NumberOfdigitsByRecursion {
	
	static int digits(int num) {
		if(num<=9)return 1;
		num=num/10;
		return 1+digits(num);
	}

	public static void main(String[] args) {
		System.out.println(digits(1234567890));

	}

}
