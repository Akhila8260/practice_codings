package grooming.code;

import java.util.Arrays;

public class MergeTwoArray {
	
	
	public static int[] arraymerge(int a[],int b[]) {
		int c[]=new int [a.length+b.length];
		int i=0,j=0,k=0;
		while(i<a.length&&j<b.length) {
			if(a[i]<b[j]) {
				c[k]=a[i];
				
				k++;
				i++;
			}
			else {
				c[k]=b[j];
				k++;
				j++;
			}
		}
		while(i<a.length) {
			c[k]=a[i];
			
			k++;
			i++;
		}
		while(j<b.length) {
			c[k]=b[j];
			
			k++;
			j++;
		}
		return c ;
	}

	public static void main(String[] args) {
		int a[]= {1,2,6,8};
		int b[]= {3,9,5,4,7};
		Arrays.sort(a);
		Arrays.sort(b);
		int c[]= arraymerge(a, b);
		System.out.println(Arrays.toString(c));
		
		
	}

}
