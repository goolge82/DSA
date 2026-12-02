package com.gut;

//import java.util.Scanner;

public class Binary {

	public static void main(String[] args) {
		
//		2. Given a sorted array of integers and a target value, find the index of the target element.
//		If the target element is not present, return -1.
//		Example:
//		Input:
//		arr = [10, 20, 30, 40, 50, 60]
//		target = 40
//		Output:
//		3

//		Scanner sc=new Scanner(System.in);
//		
//		int[] arr= {10, 20, 30, 40, 50, 60};
//		
//		int low=0;
//		int high=arr.length-1;
//		int mid=0;
//		
//		System.out.println("enter searching element index:- ");
//		int x=sc.nextInt();
//		
////		boolean found=false;
//		
//	
//
//		while(low<=high) {
//			mid=(low+high)/2;
//			
//			if(x==arr[mid]) {
//				
////				found=true;
//				System.out.println(mid);
//				break;
//				
//				
//			}
//			else if(x>arr[mid]) {
//				low=mid+1;
//			}
//			else {
//				high=mid-1;
//			}
//		}
		
//		if(!found) {
//			System.out.println("given element is not found");
//		}
		
//		sc.close();
		
		int[] arr= {10, 20, 30, 40, 50, 60};
		
		int result=search(arr,40);
		System.out.println(result);
		
	}
	
	public static int  search(int[] arr, int x) {
		
		int low=0;
		int high=arr.length-1;
		
		while(low<=high) {
			int mid=(low+high)/2;
			
			if(x==arr[mid]) {
//				System.out.println(mid);
//				break;
				return mid;
			}
			
			else if(x>arr[mid]) {
				low=mid+1;
			}
			else {
				high=mid-1;
			}
		}
		return-1;
		
	}

}
