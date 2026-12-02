package com.gut;

public class Bubble1 {

	public static void main(String[] args) {
		
		
//		1. Given an unsorted array of integers, sort the array in 
//		ascending order using the Bubble Sort algorithm.
//		Example:
//		Input:
//		arr = [5, 3, 8, 4, 2]
//		Output:
//		[2, 3, 4, 5, 8]
		
		
//		best apporve
//		In Bubble Sort, we compare adjacent elements: arr[j] and arr[j+1].
		
		int[] arr= {5, 3, 8, 4, 2};
		
		
		for(int i=0; i<arr.length; i++) {
			for(int j=0; j<arr.length-i-1; j++) {
				if(arr[j]>arr[j+1]) {
					int temp=arr[j+1];
					arr[j+1]=arr[j];
					arr[j]=temp;
					
					}
				}
			}
		
		for(int i=0; i<arr.length; i++) {
			System.out.print(arr[i]+",");
		}
		}

	}

