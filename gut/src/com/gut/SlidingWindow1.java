package com.gut;

public class SlidingWindow1 {

	public static void main(String[] args) {
		
		
//		using with one loop is sliding window
//		actual sliding window
		
		int[] arr= {2,1,5,3,4,2};
		
		int k=3;
		
		System.out.println(slid(arr,k));
		
	}

	public static int slid(int[] arr, int k) {
		
		int right=0;
		int left=0;
		
		int sum=0;
		int max=0;
		
		for(right=0; right<arr.length; right++) {
			
			sum=sum+arr[right];
			
			if(right-left+1==k) {
				if(sum>max) {
					max=sum;
				}
				
				sum=sum-arr[left];
				left++;
			}
		}
		
		return max;
	}

}
