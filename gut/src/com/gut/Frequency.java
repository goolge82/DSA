package com.gut;

public class Frequency {

	public static void main(String[] args) {
		// Frequency of Elements

		// Frequency = How many times an element appears

		// Element	Frequency
		// 10	3
		// 20	2
		// 30	1
		
		
		int[] arr= {10,20,10,20, 30,40,50,50};
		
		
		
		for(int i=0; i<arr.length; i++) {
			
			int count=0;

			int j;
			for(j=0; j<i; j++) {
				if(arr[i]==arr[j]) {
					break;
				}
			}
			if(j<i) {
				continue;
			}
			
			for(int k=0; k<arr.length; k++) {
				if(arr[i]==arr[k]) {
					count++;
				}
			}
			
			System.out.println(arr[i]+"\t"+count);
		}

	}

}

