package grooming.code;

//if n=5-> output is 5*sum(n-1)
public class SumOfgivenNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int res=sum(10);
		System.out.println(res);

	}
	static int sum(int n) {
		if(n==1)return 1;
		return n+sum(n-1);
	}

}
