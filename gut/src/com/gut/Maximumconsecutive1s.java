package com.gut;

public class Maximumconsecutive1s {

	public static void main(String[] args) {
		
		
//		Input: nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2
//				Output: 6
//				Explanation: [1,1,1,0,0,1,1,1,1,1,1]
//				Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.
//				
//				
//				1 <= nums.length <= 105
//				nums[i] is either 0 or 1.
//				0 <= k <= nums.length
		
//		shirking window1
int[] arr= {1,1,1,0,0,0,1,1,1,1,0};
		
		int left=0;
		int right=0;
		int zerocount=0;
		int max=Integer.MIN_VALUE;
		int k=2;
		
		for(right=0; right<arr.length; right++) {
			
			if(arr[right]==0) {
				zerocount++;
			}
			while(zerocount>k) {
				if(arr[left]==0) {
					zerocount--;
				}
				left++;
			}
			int len=right-left+1;
			
			if(len>max) {
				max=len;
			}
		}
		System.out.println(max);

	}

}
