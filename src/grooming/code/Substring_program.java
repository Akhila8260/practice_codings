package grooming.code;

public class Substring_program {

	public static void main(String[] args) {
		String s="malayalam";
		allSubstring(s);
		

	}
	
	public static void allSubstring(String s) {
		String max="";
		for(int i=0;i<s.length();i++) {
			for(int j=i+3;j<=s.length();j++) {
				String opString=s.substring(i, j);
				if(isPalindrome(opString) && opString.length()>max.length())
					max=opString;
			
				
			}
		}
		System.out.println(max);
			
	}
	public static boolean isPalindrome(String s) {
		if(s.length()==0 || s==null)return false;
		if(s.length()==1) return true;
		int i=0;
		int j=s.length()-1;
		while(i<j) {
			if(s.charAt(i)!=s.charAt(j))return false;
			i++;
			j--;
		}
		
		return true;
	}

}
