package grooming.code;

public class UppertoLower {
	public String tolowercase(String s) {
		
		char ch[]=s.toCharArray();
		for(int i=0;i<ch.length;i++) {
			if(ch[i]>='A' && ch[i]<='Z') {
				ch[i]=(char)(ch[i]+32);
			}
		}
		return new String(ch);
		
	}
	public static void main(String[] args) {
		UppertoLower up=new UppertoLower();
		String string = up.tolowercase("HELLO WORLD");
		System.out.println(string);

	}

}
