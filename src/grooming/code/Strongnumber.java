package grooming.code;

public class Strongnumber {

	public boolean Strong_num(int num) {
		
		
		int sum=0, org=num;
		while(num>0) {
			int digit=num%10;
			sum+=factorial(digit);
			num/=10;
		}
		
		if(sum==org) {
			System.out.println(org+" is a Stronmg number");
		}
		else {
			System.out.println(org+" is not a sotong number");
		}
		return false;
		
	}
	
	static int factorial(int n) {
		int fact=1;
		for(int i=2;i<=n;i++) {
			fact *=i;
		}
		return fact;
	}
	
	public static void main(String[] args) {
		
		Strongnumber sn=new Strongnumber();
		sn.Strong_num(145);
		
		
	}
	
}

