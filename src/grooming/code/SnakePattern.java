package grooming.code;

public class SnakePattern {
	
	public void snake(int n) {
		for(int i=1;i<=n;i++) {
			if(i%2==0) {
				int k=i*n;
				for(int j=1;j<=n;j++) 
					System.out.print(k--+"\t");
			}
		
				else {
					int k=(i-1)*n+1;
					for(int j=1;j<=n;j++) {
						System.out.print(k++ +"\t");
					}
				}
					System.out.println();
				
			}
		}
	public static void main(String[] args) {
		SnakePattern smPattern=new SnakePattern();
		smPattern.snake(5);
	}
	}


