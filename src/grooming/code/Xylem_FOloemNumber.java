package grooming.code;

public class Xylem_FOloemNumber {
	
	
	public static boolean isXylemNumber(int n) {
		int count=0;
		int temp=n;
		while(temp>0) {
			count++;
			temp=temp/10;
		}
		
		int middleSum=0;
		int sideSum=0;
		int noOfDigits=count;
		while (n>0) {
			int rem=n%10;
			if(count==1 || count==noOfDigits) {
				sideSum=sideSum+rem;
			}
			else {
				middleSum=middleSum+rem;
			}
			n=n/10;
			count--;
			
		}
		return middleSum==sideSum;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(isXylemNumber(121));

	}

}
