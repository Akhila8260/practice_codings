package grooming.code;
//input->S="java is easy"
//output->op="easy is java"
public class ReverseAmultiwordString {
	static String rev(String s){
		String a[]=s.split(" ");
		String opString="";
		for(int i=a.length-1;i>=0;i--) {
			opString=opString+a[i];
			if(i!=0) {
				opString=opString+" ";
			}
			
			
		}
		return opString;
	}

	public static void main(String[] args) {
		String s="java is easy";
		String string = rev(s);
		System.out.println(string);

	}

}
