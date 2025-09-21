package grooming.code;

public class Pascal_triangle {
	public static int[][] pascal(int n) {
		int a[][]=new int[n][];
		for(int i=0;i<a.length;i++) {
			a[i]=new int[i+1];
			for(int j=0;j<a[i].length;j++) {
				if(j==0||j==a[i].length-1) {
					a[i][j]=1;
					
				}
				else {
					a[i][j]=a[i-1][j-1]+a[i-1][j];
				}
			}
		}
		return a;
	}

	public static void main(String[] args) {
		int[][] triangle = pascal(5);

        
        for (int i = 0; i < triangle.length; i++) {
        	for (int s = 0; s < triangle.length - i; s++) {
                System.out.print(" ");
            }
            for (int j = 0; j < triangle[i].length; j++) {
                System.out.print(triangle[i][j] + " ");
            }
            System.out.println();
        }
	}
}


		
		
	



