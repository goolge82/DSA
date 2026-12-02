package com.gut;

public class Frequency1 {

	public static void main(String[] args) {
		
		
//		different apporch
		
		
		// Frequency of Elements

				// Frequency = How many times an element appears

				// Element	Frequency
				// 10	3
				// 20	2
				// 30	1
		
		
		int[] arr= {10,20,30,20,10,30,40,50};
		
		boolean[] n=new boolean[arr.length];
		
		
		System.out.println("Element|Frequency");
		for(int i=0; i<arr.length; i++) {
			int count=0;
			
			if(n[i]) {
				continue;
			}
		
		
		for(int j=0; j<n.length; j++) {
			if(arr[i]==arr[j]) {
				count++;
				
				n[j]=true;
			}
		
		}
		
		
		System.out.println(arr[i]+"\t"+count);
	}

	}
}
