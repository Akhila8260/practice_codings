package grooming.code;

public class FindallnumberSum {
	public int find_Number_Sum(String s) {
		int sum=0;
		for (int i=0;i<=s.length()-1;i++) {
			char ch=s.charAt(i);
			if(ch>='0'&&ch<='9') {
				sum=sum+ch-'0';
//				sum=sum+ch-48;
			}
		}
		return sum;
	}
	
	public static void main(String[] args) {
		FindallnumberSum sm=new FindallnumberSum();
		int result=sm.find_Number_Sum("ch12yt3o9h6h7");
		System.out.println(result);
	}

}
