package grooming.code;

public class ReverseAstringOrArray {
	
	
	static String reverse(String s) {
		char ch[]=s.toCharArray();
		int i=0;
		int j=s.length()-1;
		while(i<j) {
			char c=ch[i];
			ch[i]=ch[j];
			ch[j]=c;
			i++;
			j--;
		}
		
		return new String(ch);
		
	}

	public static void main(String[] args) {
		String s="java is easy";
		String rev = reverse(s);
		System.out.println(rev);

	}

}
