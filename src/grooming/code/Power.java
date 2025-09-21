package grooming.code;

public class Power {
	
	public static int power(int x,int y) {
		if(y==0)return 1;
	int temp=power(x, y/2);
	if(y==1) return x;
	if(y%2==0)
		return temp*temp;
	else {
		return temp*temp*x;
	}
	}

	public static void main(String[] args) {
		int powerof = power(5, 7);
		System.out.println(powerof);
		

	}

}
