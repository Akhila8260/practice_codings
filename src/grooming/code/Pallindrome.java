package grooming.code;

public class Pallindrome {

	
	public boolean Pallindrome(int num) {
		int reverse=0;
		int original=num;
		while(num>0) {
			int digit= num%10;
			reverse=reverse*10+digit;
			num/=10;
		}
		if(reverse==original) {
			System.out.println(original+" is a palindrome number");
			return true;
		}
		else {
			return false;
		}
		
		
	
	}
}
