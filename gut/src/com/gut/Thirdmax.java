package com.gut;

public class Thirdmax {

	public static void main(String[] args) {
		
//		2. Given an array of integers, find the third largest distinct element.
//		Example:
//		Input:
//		arr = [10, 20, 4, 45, 99]
//		Output:
//		20
//		Constraint:
//		Do not sort the array
//		Time Complexity: O(n)
		
		int[] arr= {10,20,20,4,4};
		
		
		int first=arr[0];
		int sec=arr[0];
		int third=arr[0];
		for(int i=0; i<arr.length; i++) {
			if(first<arr[i]) {
				third=sec;
				sec=first;
				first=arr[i];
			}
			
			else if(sec<arr[i] && first!=arr[i]) {
				third=sec;
				sec=arr[i];
			}
			else if(third<arr[i] && sec!=arr[i] && first!=arr[i]) {
				third=arr[i];
			}
			
		}
		System.out.println("first max is:-"+first);
		System.out.println("second max:-"+sec);
		System.out.println("third max:-"+third);

	}

}
