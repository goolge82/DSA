package com.gut;

public class Secondmax {

	public static void main(String[] args) {
	
		
//		2. Given an array of integers, find the second largest element.
//		Example:
//		Input:
//		arr = [12, 45, 67, 23, 89, 54]
//		Output:
//		67
//		Constraint:
//		Do not sort the array
//		Time Complexity: O(n)
		
		
		int[] arr= {12,45,67,23,89,54};
		
		int fmax=arr[0];
		int secmax=arr[0];
		for(int i=0; i<arr.length; i++) {
			
			if(fmax<arr[i]) {
				secmax=fmax;
				fmax=arr[i];
			}
			else {
				if(secmax<arr[i] && fmax!=arr[i]) {
					secmax=arr[i];
				}
			}
			
		}
		
		System.out.println(secmax);

	}

}
