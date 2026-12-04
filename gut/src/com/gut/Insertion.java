package com.gut;

public class Insertion {

	public static void main(String[] args) {
	
//		1. Given an array of integers, sort the array using Insertion Sort.
//		Example:
//		Input:
//		arr = [12, 11, 13, 5, 6]
//		Output:
//		[5, 6, 11, 12, 13]
		
		int[] arr= {12, 11, 13, 5, 6};
		
		
		
		for(int i=0; i<arr.length; i++) {
			
			int k=arr[i];
			
			int j=i-1;
			
			while(j>=0 && arr[j]>k) {
				arr[j+1]=arr[j];
				j--;
			}
			
			arr[j+1]=k;
		}

		for(int i=0; i<arr.length; i++) {
			System.out.print(arr[i]+",");
		}
	}

}
