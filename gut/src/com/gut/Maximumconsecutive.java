package com.gut;

public class Maximumconsecutive {

	public static void main(String[] args) {
		
		
//		input  arr=1,1,0,1,1,1
//		output=3;
		
		int[] arr= {1,0,1,1,0,1};

		int count=0;
		int max=0;
		
		for(int right=0; right<arr.length; right++) {
			if(arr[right]==1) {
				count++;
			}
			if(arr[right]==0) {
				count=0;
			}
		}
		if(count>max) {
			max=count;
		}
		
	    System.out.println(max);

	}

}
