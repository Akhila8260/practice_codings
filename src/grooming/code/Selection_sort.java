package grooming.code;

import java.util.Arrays;

public class Selection_sort {
	
	public static void selectionsort(int a[]) {
		for(int i=0;i<a.length-1;i++) {
			int min =i;
			for(int j=i+1;j<a.length;j++) {
				if(a[j]<a[min])
					min=j;
			}
			if(min!=i) {
				int temp=a[min];
				a[min]=a[i];
				a[i]=temp;
			}
		}
	}
	public static void main(String[] args) {
		int a[]= {9,6,2,8,4,1,3,5,7};
		selectionsort(a);
		System.out.println(Arrays.toString(a));
	}

}
