package grooming.code;

public class String_program {
	
	
	public void printcontent(String s) {
		String uc="";
		String lc="";
		String digits="";
		String Symbols="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch>='A' && ch<='Z') {
				uc=uc+ch;
			}
			else if (ch>='a' && ch<='z') {
				lc=lc+ch;
			}
			else if (ch>='0'&&ch<='9') {
				digits=digits+ch;
			}
			else {
				Symbols=Symbols+ch;
			}
		}
		System.out.println(uc+"\n"+lc+"\n"+digits+"\n"+Symbols);
		
	}

	public static void main(String[] args) {
		String_program st=new String_program();
		st.printcontent("hElL@#o12Wo$_rld");
		

	}

}
