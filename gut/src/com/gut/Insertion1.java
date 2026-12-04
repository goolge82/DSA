package com.gut;

public class Insertion1 {

	public static void main(String[] args) {
		
		
		
//		another apporch for insertion sort
		int[] arr= {12,11,13,5,6};
		
		for(int i=1; i<arr.length; i++) {
			
			int current=i;
			int pervious=i-1;
			
			while(pervious>=0 && arr[pervious]>arr[current]) {
				
				int temp=arr[current];
				arr[current]=arr[pervious];
				arr[pervious]=temp;
				pervious--;
				current--;
			}
			
		}
		
		for(int i=0; i<arr.length; i++) {
			System.out.println(arr[i]+",");
		}

	}

}
