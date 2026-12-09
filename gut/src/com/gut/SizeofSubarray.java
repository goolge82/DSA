package com.gut;

public class SizeofSubarray {

	public static void main(String[] args) {
		
		int[] arr= {2,1,5,4,3,2};
		
		int size=3;
		
		for(int i=0; i<=arr.length-size; i++) {
			for(int j=i; j<i+size; j++) {
				System.out.print(arr[j]+" ");
			}
			System.out.println();
		}

	}

}
