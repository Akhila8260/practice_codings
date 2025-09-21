package grooming.code;

import java.util.HashMap;
import java.util.Map;

	public class FrequencyOfElement {
		public static void count(int a[]) {
			Map<Integer, Integer> map=new HashMap<Integer,Integer>();
			for(int i:a) {
				if(map.get(i)==null) {
					map.put(i, 1);
				}
				else {
					int temp=map.get(i);
					temp++;
					map.put(i,temp);
				}
			}
			System.out.println(map);
		}

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			int a[]= {3,1,3,4,2,4,4,3,1};
			count(a);

		}

	}


